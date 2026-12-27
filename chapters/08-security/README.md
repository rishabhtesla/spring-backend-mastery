# Chapter 08: Security

## Code

- [Security configuration](../../src/main/java/com/rishabh/springmastery/config/SecurityConfiguration.java)
- [HTTP security tests](../../src/test/java/com/rishabh/springmastery/integration/TaskApiIntegrationTest.java)

## Authentication versus authorization

HTTP Basic authenticates the local learner account. Authorization rules permit health publicly and require role `LEARNER` for `/api/**`.

The password is local demonstration data, encoded at startup, and must not be copied into production. Production usually delegates identity to OAuth2/OIDC and validates tokens as a resource server.

CSRF is disabled because this project uses an API with Authorization headers and no cookie-authenticated browser session. If cookie sessions are added, reevaluate CSRF rather than copying this configuration blindly.

## Break/fix

Change `/api/**` to `permitAll`. Run the unauthenticated integration test and observe loss of the security contract.
