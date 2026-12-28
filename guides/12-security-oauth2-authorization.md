# Guide 12: Security, OAuth2 Resource Servers, and Authorization

> **Format:** written, offline-first guide. **Current code:** local HTTP Basic authentication and role-based endpoint protection support the runnable learning API. **Not implemented by this guide:** an authorization server, OIDC provider, JWT decoder configuration, client credentials, keys, tokens, or external identity integration.

## Outcome

Explain authentication, token validation, and authorization as separate decisions. Design a Spring resource server that accepts only intended tokens and still enforces domain-level ownership and tenant rules.

## 12.1 Name the actors precisely

| Actor | Responsibility |
|---|---|
| Resource owner | Person or workload whose authority is represented |
| Authorization server | Authenticates/authorizes and issues access tokens |
| OIDC provider | Adds identity authentication/ID-token concerns when OIDC is used |
| Client | Requests a token for a defined flow and audience |
| Resource server | Validates access token and enforces API authorization |
| API/domain layer | Applies resource, tenant, state, and business-policy checks |

OAuth2 is delegated authorization. OIDC adds an identity layer. A resource server does not accept a JWT merely because it decodes; it verifies issuer, signature via trusted keys, expiration/not-before, audience/resource indicator, and the expected authorization claims.

## 12.2 Build the authorization matrix first

For each endpoint, record the action, resource, allowed roles/scopes, tenant/ownership rule, and deny behavior.

| Action | Coarse grant | Fine-grained decision | Safe denial |
|---|---|---|---|
| List tasks | `tasks.read` | Only caller's tenant | `403` or filtered result by documented policy |
| Read task | `tasks.read` | Task tenant and ownership/support policy | Avoid disclosing another tenant's existence |
| Complete task | `tasks.write` | Tenant, task state, assignee/manager rule | `403` or business conflict, consistently documented |
| Admin audit | `tasks.audit` | Explicit support/admin boundary and audit | Deny by default and log decision safely |

Keep coarse route rules near the transport boundary and put resource decisions where the loaded domain object and caller context can be compared. Do not encode every business rule into a role name or trust a caller-supplied tenant header.

## 12.3 Token and session safety questions

- Which issuer and audiences are accepted, and how are key rotations handled?
- Which grant fits the client? Browser/mobile public clients need a different flow from a machine workload. Do not put a secret in a browser.
- What scopes represent API capabilities, and which claims are only identity attributes?
- How do clock skew, expiry, revocation/revocation latency, disabled users, and logout affect risk?
- Which identifiers may enter logs, and which token values must never be logged?
- How are CORS, CSRF, rate limits, request size, and error detail evaluated for the actual client model?

A future Spring Security implementation can enforce these answers. This guide intentionally does not provide issuer URLs or token material.

## 12.4 Common failures and defenses

| Failure | Defense |
|---|---|
| Accepting any issuer with a valid signature | Pin trusted issuer and audience; test rejected foreign tokens. |
| Checking only a role at the route | Check tenant/resource ownership after lookup. |
| Returning `404`/`403` inconsistently | Define anti-enumeration behavior and test it. |
| Logging `Authorization` headers or raw tokens | Redact secrets; log correlation, subject hash/ID only under policy. |
| Treating a frontend claim as authority | Validate token server-side and consult authoritative domain state when needed. |
| One long-lived broad token everywhere | Use least scope, bounded lifetime, rotation, and workload identity appropriate to the environment. |

## 12.5 Future test plan

Write tests at three boundaries: token validation (issuer/audience/time/signature failure), route authorization (missing scope/role), and object authorization (wrong tenant/owner). Add negative tests for an administrator who is not entitled to a particular tenant and a valid token whose account is disabled according to the domain policy. Include audit-event assertions without including raw credentials.

## Interview checkpoint

**Question:** How would you replace Basic auth with OAuth2 in this API?

**Answer:** I would make the service a resource server and define trusted issuer, audience, signing-key rotation, required scopes, and failure behavior. Route rules handle coarse capabilities, while the service checks tenant and object ownership using the authenticated principal. I would test invalid claims separately from authorization failures, redact tokens from logs, and keep secrets/configuration outside source control. I would not claim the switch is complete until the identity provider, configuration, and tests exist.

## Practice and review

Create an authorization matrix for task reader, editor, manager, support, and service workload. For each, name the scope, object-level rule, audit record, and denial response. Mark which decision can be made from a token and which needs a database lookup.
