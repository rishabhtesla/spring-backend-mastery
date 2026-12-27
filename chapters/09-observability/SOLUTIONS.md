# Solution Notes

Use Micrometer counters/timers with bounded-cardinality tags; never use task IDs as metric tags. Liveness should usually remain true for recoverable dependency outages, while readiness can stop traffic until required dependencies recover.
