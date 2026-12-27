# Solution Notes

Use domain/application exceptions for expected failures and a centralized adapter for status mapping. Add machine-readable codes as ProblemDetail properties. Log unexpected failures with request ID and causal chain, then return generic server detail.
