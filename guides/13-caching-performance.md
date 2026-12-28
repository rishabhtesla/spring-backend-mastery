# Guide 13: Caching and Performance

> **Format:** written, offline-first guide. **Current code:** the learning application has JPA, H2, Actuator, and request IDs. **Not implemented by this guide:** a cache provider, distributed cache, load generator, production database tuning, or performance deployment.

## Outcome

Measure the bottleneck before caching. Then choose a cache policy whose invalidation, staleness, failure behavior, and capacity match the API's real needs.

## 13.1 Use a hypothesis, not a cache reflex

Start with a user-visible symptom: p95 task-list latency is high, database connections wait, or a read-heavy reference dataset dominates queries. Instrument and reproduce the path before changing it.

```text
request rate + payload size + p50/p95/p99 latency + error rate
+ database query count/plan + pool wait + cache hit/miss
= evidence for the next change
```

A cache cannot repair an N+1 query on a miss, missing index, oversized JSON, blocking downstream call, or unbounded page size. It can make invalidation and incident recovery harder.

## 13.2 Diagnose by layer

| Symptom | First evidence | Likely next step |
|---|---|---|
| Slow list endpoint with many SQL statements | Query count and trace span breakdown | Fetch only required DTO fields; remove N+1; paginate |
| One expensive filtered query | Explain plan and index/selectivity review | Add/adjust index only after measuring write cost |
| Pool waits and timeouts | Active/idle/pending pool metrics and DB saturation | Bound concurrency, shorten transactions, tune capacity |
| Large response latency | Payload size, serialization time, client needs | Trim fields, page, compress where appropriate |
| Repeated stable reference lookup | Hit-rate estimate and staleness tolerance | Consider local/cache-aside read cache |

Set an SLO or target before optimization. For example, define a p95 latency and error budget for a known endpoint and traffic envelope. A benchmark without representative data, concurrency, and warm/cold behavior is only a clue.

## 13.3 Cache design card

Before implementation, fill every field:

| Field | Decision |
|---|---|
| Value and owner | What authoritative data is copied, and who can change it? |
| Key | Include tenant, locale, permissions, version/filter where required; never allow cross-tenant reuse. |
| Read strategy | Cache-aside, read-through, write-through, or no cache, with reason. |
| Freshness | TTL and explicit invalidation; state acceptable stale duration. |
| Failure mode | Is cache failure a safe database fallback, an error, or degraded response? |
| Stampede control | Single-flight/request coalescing, jitter, preload, or bounded fallback. |
| Capacity | Size, eviction, serialization, and hot-key behavior. |
| Observability | Hit/miss, evictions, load latency, stale serves, and key-cardinality safeguards. |

For mutable task state, a cache is often harder than reading an indexed row. For a catalog-like value, cache-aside may be reasonable if stale reads are tolerated and invalidation is owned by the writing path.

## 13.4 Database and JPA performance rules

Keep `open-in-view` disabled, map query results to DTOs inside an intentional transaction, and inspect generated SQL for the real use case. Pagination must have deterministic order and a bounded size. Do not fetch a large object graph "just in case." Avoid long transactions that hold connections or locks while calling remote services.

Use the target database for final query-plan decisions. H2's PostgreSQL compatibility mode is useful for the current learning tests but does not prove PostgreSQL planner, lock, index, collation, or type behavior. A future Testcontainers lab should run representative schema and query assertions locally in CI.

## 13.5 Load and regression plan

1. Establish a baseline with production-like data shape and concurrency, without exposing real data.
2. Record p50/p95/p99 latency, throughput, errors, query count, pool waits, CPU, and memory.
3. Change one hypothesis at a time.
4. Compare warm and cold cache behavior, including cache outage and invalidation delay.
5. Set regression thresholds that reflect the endpoint's SLO rather than a single laptop result.

## Interview checkpoint

**Question:** When would you introduce Redis for an API?

**Answer:** Only after measurement shows a read pattern whose source-of-truth cost and freshness tolerance justify it. I define the tenant-safe key, TTL, invalidation owner, cache-aside failure behavior, stampede control, memory budget, and hit-rate/latency metrics. If a query is slow because of N+1 or a missing index, I fix that first. A cache improves one cost path but adds consistency and operational work.

## Practice and review

Choose either a task list or a reference lookup. Write the hypothesis, metrics, cache design card, cache-outage behavior, and a test for stale data. Explain why you would reject caching if the data is authorization-sensitive or changes too frequently.
