# verse-identity-service

The authentication and identity service for the Verse platform. It runs as an OAuth2 authorisation server (Spring Authorization Server), issues RS256-signed JWTs with role claims, and manages user accounts, roles and seller profiles. All other Verse services validate tokens against this service's JWKS endpoint — they never call it per-request.

## Quick start

```bash
# 1. Start MySQL
docker compose up -d

# 2. Copy dev config and fill in your values
cp src/main/resources/application-dev.yml.example src/main/resources/application-dev.yml

# 3. Run the service
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

The service starts on `http://localhost:8081`.  
Swagger UI: `http://localhost:8081/swagger-ui`  
JWKS endpoint: `http://localhost:8081/oauth2/jwks`

## Running tests

```bash
./mvnw test          # unit tests
./mvnw verify        # unit + integration tests (requires Docker)
```

## Further reading

Architecture, ADRs, service contracts and coding conventions live in [verse-systems-docs](https://github.com/verse-systems/verse-systems-docs).
