# Guide 11: API Contracts, Versioning, Idempotency, and Pagination

> **Format:** written, offline-first guide. **Current code:** the Study Task API demonstrates DTOs, validation, `ProblemDetail`, and one idempotent domain transition. **Not implemented by this guide:** an idempotency store, API-version routing, cursor persistence, or new endpoints.

## Outcome

Design HTTP contracts that remain predictable when clients retry, lists grow, and fields change. A controller signature is not the contract; status codes, errors, headers, ordering, and retention rules are part of it.

## 11.1 Define the contract before implementation

Write a compact contract card for each endpoint:

| Field | Questions to settle |
|---|---|
| Resource and verb | Is it a read, a replace, a partial update, or a command? |
| Success | Exact status, representation, location/header, and stable identifiers |
| Validation | Which inputs are rejected before work begins? |
| Conflict | What proves stale state, duplicate identity, or invalid transition? |
| Failure | Which `ProblemDetail` type/code is safe and actionable for a client? |
| Retry | Is retry allowed? If yes, what makes it repeatable? |
| Evolution | Which fields are additive, deprecated, or intentionally private? |

Expose DTOs rather than JPA entities. Keep error types stable enough for clients to branch on a machine-readable code, not message text. Do not leak stack traces, table names, internal authorization detail, or secrets in a problem response.

## 11.2 Idempotency is stored behavior

For a retryable create command, require or document an `Idempotency-Key`. Store it with the authenticated caller/tenant, request fingerprint, operation state, resulting resource or response snapshot, timestamps, and a bounded retention policy.

```text
same caller + same key + same fingerprint -> return original outcome
same caller + same key + different fingerprint -> reject as key misuse
new key -> execute once inside a local transaction with uniqueness protection
```

A key is not a cache key shared by every user. Decide whether a server crash in `IN_PROGRESS` returns retry-later, polls an operation resource, or safely resumes. Put a unique database constraint behind the application lookup; two concurrent requests can both miss an in-memory check.

## 11.3 Evolve without surprising clients

Prefer additive optional fields, new endpoints, or a capability/feature field before a new media type or path version. Version only when compatibility cannot be preserved. A rename can be additive for a transition period: emit both fields, document a deprecation date, measure old-field use where possible, and remove only after the support window.

Do not make a field's units, precision, null semantics, authorization visibility, or sort order change silently. Documentation examples and contract tests should assert those semantics.

## 11.4 Pagination is a consistency decision

Offset pagination is easy to explain and acceptable for small, stable administrative lists. It becomes slow for deep pages and can skip/duplicate entries when rows are inserted or deleted ahead of the offset. Cursor/keyset pagination uses a stable, indexed ordering tuple, such as `(created_at, id)`, and returns an opaque next cursor.

| Decision | Requirement |
|---|---|
| Sort | Always specify a deterministic tie-breaker, usually a unique ID. |
| Cursor | Encode only the ordering position; sign or protect it if client tampering matters. |
| Filters | Bind a cursor to the filters/sort that created it or reject mismatches. |
| Consistency | State whether the list is a moving view or needs a snapshot token. |
| Limits | Cap page size and provide a default to protect the database and response size. |

Cursor pagination does not create a globally consistent snapshot by itself. It creates a practical stable traversal for a stated sort and filter.

## 11.5 Tests to ask for before implementation

- Controller tests for required fields, invalid values, media type, and error shape.
- Integration tests for duplicate idempotency keys racing concurrently.
- Contract tests that assert additive fields do not break a representative old client.
- Pagination tests with equal timestamps, inserts between pages, invalid cursor/filter combinations, and maximum page size.
- Authorization tests proving a result list does not reveal another tenant's metadata through count, cursor, or error behavior.

## Interview checkpoint

**Question:** A client retries `POST /tasks` after a timeout. How do you prevent duplicates?

**Answer:** I make a client-provided idempotency key part of the contract. The service stores the caller, key, request fingerprint, state, and original outcome behind a unique constraint in the same local transaction as the created resource. The same key and payload replay the original outcome; the same key with different input is rejected. I define retention and an in-progress response, then test concurrent duplicates and a timeout after commit. A timeout alone never proves the first request failed.

## Practice and review

Write a contract card for `GET /tasks` with cursor pagination and tenant filtering. Then add an `Idempotency-Key` design for `POST /tasks`. Explain which changes are documentation-only, which need schema support, and why none of them is currently implemented by this guide.
