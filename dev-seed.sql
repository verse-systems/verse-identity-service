-- DEV SEED — OAuth2 registered clients
-- Run once against verse_identity_service after Liquibase migrations.
-- DO NOT commit real secrets. This file is for local development only.

-- ============================================================
-- Client 1: verse-postman-client
-- Use this in Postman → Authorization → OAuth 2.0 → Authorization Code + PKCE
--   Auth URL:     http://localhost:8081/oauth2/authorize
--   Token URL:    http://localhost:8081/oauth2/token
--   Client ID:    verse-postman-client
--   Client secret: (leave blank — public client with PKCE)
--   Redirect URI: https://oauth.pstmn.io/v1/callback
--   Scope:        openid
-- ============================================================
INSERT INTO oauth2_registered_client (
    id, client_id, client_id_issued_at, client_secret, client_secret_expires_at,
    client_name, client_authentication_methods, authorization_grant_types,
    redirect_uris, post_logout_redirect_uris, scopes, client_settings, token_settings
) VALUES (
    'postman-client-id',
    'verse-postman-client',
    NOW(),
    NULL,
    NULL,
    'Verse Postman Client',
    'none',
    'authorization_code,refresh_token',
    'https://oauth.pstmn.io/v1/callback',
    NULL,
    'openid,profile',
    '{"@class":"java.util.Collections$UnmodifiableMap","settings.client.require-proof-key":true,"settings.client.require-authorization-consent":false}',
    '{"@class":"java.util.Collections$UnmodifiableMap","settings.token.reuse-refresh-tokens":true,"settings.token.id-token-signature-algorithm":["org.springframework.security.oauth2.jose.jws.SignatureAlgorithm","RS256"],"settings.token.access-token-time-to-live":["java.time.Duration",3600.000000000],"settings.token.access-token-format":{"@class":"org.springframework.security.oauth2.server.authorization.settings.OAuth2TokenFormat","value":"self-contained"},"settings.token.refresh-token-time-to-live":["java.time.Duration",86400.000000000],"settings.token.authorization-code-time-to-live":["java.time.Duration",300.000000000],"settings.token.device-code-time-to-live":["java.time.Duration",300.000000000]}'
);

-- ============================================================
-- Client 2: verse-internal-client
-- Use this for service-to-service Client Credentials calls.
--   Token URL:    http://localhost:8081/oauth2/token
--   Client ID:    verse-internal-client
--   Client secret: verse-internal-secret
--   Grant type:   client_credentials
--   Scope:        openid
-- ============================================================
INSERT INTO oauth2_registered_client (
    id, client_id, client_id_issued_at, client_secret, client_secret_expires_at,
    client_name, client_authentication_methods, authorization_grant_types,
    redirect_uris, post_logout_redirect_uris, scopes, client_settings, token_settings
) VALUES (
    'internal-client-id',
    'verse-internal-client',
    NOW(),
    '{noop}verse-internal-secret',
    NULL,
    'Verse Internal Service Client',
    'client_secret_basic',
    'client_credentials',
    NULL,
    NULL,
    'openid',
    '{"@class":"java.util.Collections$UnmodifiableMap","settings.client.require-proof-key":false,"settings.client.require-authorization-consent":false}',
    '{"@class":"java.util.Collections$UnmodifiableMap","settings.token.reuse-refresh-tokens":true,"settings.token.id-token-signature-algorithm":["org.springframework.security.oauth2.jose.jws.SignatureAlgorithm","RS256"],"settings.token.access-token-time-to-live":["java.time.Duration",3600.000000000],"settings.token.access-token-format":{"@class":"org.springframework.security.oauth2.server.authorization.settings.OAuth2TokenFormat","value":"self-contained"},"settings.token.refresh-token-time-to-live":["java.time.Duration",86400.000000000],"settings.token.authorization-code-time-to-live":["java.time.Duration",300.000000000],"settings.token.device-code-time-to-live":["java.time.Duration",300.000000000]}'
);
