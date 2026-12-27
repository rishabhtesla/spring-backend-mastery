# Interview Revision

**30 seconds:** I separate internal failure meaning from external HTTP representation. Controller advice maps expected domain errors to stable ProblemDetail responses while unexpected failures remain 500 and are logged with context.
