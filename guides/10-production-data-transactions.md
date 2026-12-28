# Guide 10: Production Data, Transactions, Locking, and Migrations

> **Format:** written, offline-first guide. **Current code:** the Study Task API uses JPA/Hibernate with disposable H2 and an `@Version` field. **Not implemented by this guide:** PostgreSQL, Flyway, Testcontainers, production profiles, or migration files.

## Outcome

Choose a local transaction boundary and a concurrency strategy without treating a database transaction as a distributed guarantee. Produce a migration plan that can be rehearsed before release.

## 10.1 Start with the invariant

For a task application, write the rule before the annotation: "a completion cannot silently overwrite a newer priority or ownership change." List the rows that must change together. If all rows belong to one database, one short local transaction can protect that invariant. A remote notification, payment, or service call is outside that atomic boundary even if it happens inside a Java method.

```text
load task(version=7) -> validate transition -> update where id=? and version=7 -> version=8
```

An update count of zero means another writer won. That is a conflict to resolve, not a reason to repeat an unsafe command blindly.

## 10.2 Pick isolation and locking deliberately

| Situation | Default | Why | Cost to name |
|---|---|---|---|
| Rare conflicting edits | Optimistic version column | Detects stale writes without holding a lock during think time | Caller needs a conflict response/retry path |
| Short stock-like critical section with frequent contention | Short pessimistic lock or atomic conditional update | Serializes a small, well-understood update | Blocking, timeouts, deadlocks, lower throughput |
| Aggregate calculation across many rows | Database constraint or carefully chosen isolation/query design | Keeps the invariant near authoritative data | Higher isolation can reduce concurrency |
| Cross-service change | Local transaction plus explicit protocol | Avoids pretending two databases are one transaction | Requires retry, compensation, or reconciliation |

Do not use `synchronized` as a multi-instance data lock. Do not rely on H2 behavior as proof of PostgreSQL behavior. In a future durable-data lab, reproduce contention against the target database and assert the API-level conflict outcome.

## 10.3 Design the production persistence path

A production profile should make the database explicit, use least-privilege credentials supplied outside source control, set connection-pool bounds from database capacity, and set Hibernate to validate rather than mutate production schemas. The future implementation can use PostgreSQL, Flyway, and Testcontainers; this guide adds none of those dependencies.

A migration needs an owner, review, execution time estimate, lock behavior, backfill plan, and verification query. Treat a migration as application code with a compatibility contract.

### Expand-contract example

1. Add a nullable `due_at` column or a compatible default. Keep old application versions working.
2. Deploy code that reads a missing value safely and writes the new value when available.
3. Backfill in bounded batches. Monitor lock time, error rate, and replication/load impact in the real environment.
4. Validate completeness with a query and application metric.
5. In a later release, add `NOT NULL` only after every active writer is compatible. Remove old compatibility code later.

Do not edit an already-applied migration. Do not combine a large table rewrite, a new required field, and an application behavior change without an escape plan.

## 10.4 Transaction boundaries and failure windows

Keep transactions short: load/validate/write/commit. Avoid slow network calls, user interaction, unbounded loops, and file I/O while locks are held. For each service method, ask:

- What durable rows commit together?
- Which checked/unchecked failures roll back under the configured policy?
- Can an exception occur after an external side effect succeeded?
- Does an event listener run before or after commit, and is it durable?
- What database constraint protects the invariant if another code path bypasses service logic?

The existing local Spring event is intentionally not durable cross-process delivery. For an outbox and relay discussion, use the canonical Microservices Masterclass and Event-Driven Systems curricula rather than silently upgrading this behavior.

## 10.5 Test plan for a future implementation

| Test | What it proves |
|---|---|
| Repository integration test on target PostgreSQL | SQL, index, lock, and constraint behavior are not only H2-compatible |
| Migration-from-previous-version test | A real old schema upgrades and application validation succeeds |
| Concurrent update test | One stale writer receives a defined conflict, not a silent overwrite |
| Constraint-race test | Unique/check constraints protect the invariant under parallel requests |
| Transaction rollback test | A failed local operation leaves no half-written state |

## Interview checkpoint

**Question:** How would you prevent two requests from overselling a finite resource?

**Answer:** I first put the invariant in the owning database, usually with a conditional update or constraint. For low contention I use optimistic locking and return a conflict so the caller refreshes or retries safely. For a short, highly contended reservation I may use a pessimistic lock with a bounded timeout, while measuring lock waits and deadlocks. I keep the transaction local and short, test the race against PostgreSQL, and do not claim it makes a remote payment atomic.

## Practice and review

Draw a `complete task` race with two readers at version 7. State the SQL-level or ORM-level conflict signal, HTTP response, client action, metric, and alert threshold. Then write an expand-contract plan for adding a required tenant identifier. Your plan is complete only if an older application version can coexist during the rollout.
