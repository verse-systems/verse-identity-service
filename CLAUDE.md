# CLAUDE.md — verse-identity-service

## What this service is

**Service:** `verse-identity-service`
**Base package:** `com.verse_systems.verse_identity_service`
**Responsibility:** Issues and refreshes OAuth2/OIDC tokens via Spring Authorization Server; manages user accounts, credentials, roles and seller profiles.

Refer to `verse-systems-docs/architecture/service-map.md` for the full service definition.

## Non-negotiable rules

Read `verse-systems-docs/standards/java-spring-conventions.md` before writing any code. The critical rules:

1. **Layered architecture:** `Controller → Service → Repository`. No business logic in controllers.
2. **DTOs at the boundary:** Entities never leave the service layer.
3. **Constructor injection only.** Use `@RequiredArgsConstructor` with `final` fields.
4. **One `GlobalExceptionHandler`.** All exceptions map to the standard error envelope.
5. **Liquibase migrations are additive.** Never modify an already-applied changeset.
6. **No `@Autowired` on fields.**

## Service-specific rules

- This service runs Spring Authorization Server. It does **not** install the OAuth2 Resource Server filter — it is the authorisation server, not a resource server.
- Token endpoints (`/oauth2/token`, `/oauth2/jwks`, etc.) are handled by the framework — do not write controllers for them.
- The `roles` claim is added to every access token via a `OAuth2TokenCustomizer` bean — never hardcode roles in tokens elsewhere.
- User passwords are encoded with `BCryptPasswordEncoder` — never store plain-text passwords.
- This service calls nothing via REST — it is the root-of-trust service.
- This service publishes no Kafka events in the MVP.

## Package layout

```
com.verse_systems.verse_identity_service
├── config/           AuthorizationServerConfig, SecurityConfig, OpenApiConfig
├── controller/       AuthController (register), UserController, SellerProfileController
├── dto/
│   ├── request/      RegisterRequest, UpdateUserRequest, CreateSellerProfileRequest, etc.
│   └── response/     UserResponse, SellerProfileResponse, etc.
├── domain/           User, UserRole, SellerProfile (entities)
├── repository/       UserRepository, SellerProfileRepository
├── service/          UserService, SellerProfileService
├── exception/        GlobalExceptionHandler, VerseException subtypes
└── mapper/           UserMapper, SellerProfileMapper (MapStruct)
```

## Running locally

```bash
docker compose up -d        # starts MySQL on port 3302
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

## Environment variables (dev values in application-dev.yml)

| Variable | Purpose |
|---|---|
| `DB_URL` | JDBC URL (dev: set directly in application-dev.yml) |
| `DB_USERNAME` | Database username |
| `DB_PASSWORD` | Database password |
