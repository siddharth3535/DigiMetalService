# Production Deployment TODO List
## DigiMetalService (Dhani Wallet Integration)

This checklist outlines the critical steps required to transition from the current "Sandbox/Development" state to a secure, high-volume production environment.

### 1. External API Configuration
- [ ] **Augmont Credentials**: Replace the `dummy-client-id` and `dummy-client-secret` in `application.properties` with actual Production credentials provided by Augmont.
- [ ] **Base URL Update**: Switch `AUGMONT_BASE_URL` in `AugmontApiConstants.java` from `https://api-sandbox.augmont.com` to the official Augmont Production endpoint.
- [ ] **Environment Profiling**: Use Spring Profiles (`application-prod.properties`) to manage these secrets instead of hardcoding defaults.

### 2. Infrastructure & Caching
- [ ] **Redis Cluster Setup**: Point `spring.data.redis.host` and `port` to your production Redis cluster (e.g., ElastiCache or internal Redis).
- [ ] **Redis Security**: Enable and configure `spring.data.redis.password` in the production property file.
- [ ] **Persistence**: Ensure Redis has a persistence policy (RDB/AOF) enabled so the 23-hour token isn't lost during a Redis reboot.

### 3. Security & Validation
- [ ] **Incoming Auth**: Implement JWT/OAuth validation in the REST Controllers to ensure only authorized Dhani Wallet services can call these endpoints.
- [ ] **IP Whitelisting**: Ensure the server outbound IPs are whitelisted by Augmont's firewall.
- [ ] **SSL/TLS**: Ensure the service is running behind an SSL-terminated load balancer or has a proper certificate configured.
- [ ] **OpenAPI/Swagger Security**: Disable Swagger UI (`springdoc.swagger-ui.enabled=false`) or secure it behind an admin login for the production environment to prevent unauthorized API exploration.

### 4. Observability & Logging
- [ ] **Log Aggregation**: Ensure the SLF4J logs (with our AOP masked PII) are being shipped to a log aggregator like ELK (Elasticsearch, Logstash, Kibana) or Splunk.
- [ ] **Alerting**: Set up alerts for `PROVIDER_ERROR` log entries or high execution times (> 500ms) detected by the AOP timers.
- [ ] **Metrics**: Integrate Micrometer/Prometheus to track the number of successful vs failed transactions per provider.

### 5. Functional Refinement
- [ ] **SafeGold Strategy**: Create `SafeGoldProviderImpl.java` if you decide to add a second provider for redundancy.
- [ ] **Error Mapping**: Expand the `GlobalExceptionHandler` to map specific Augmont numeric error codes to Dhani-specific business error codes.
- [ ] **Invoice Storage**: Update `getBuyInvoice` to download and stream the PDF to a Dhani S3 bucket instead of just returning a raw Augmont URL (for better user privacy).

### 6. DevOps & CI/CD
- [ ] **Health Checks**: Configure `/actuator/health` to monitor both the app and the Redis connection.
- [ ] **Containerization**: Finalize the `Dockerfile` for Kubernetes/Docker deployment.
- [ ] **JUnit Coverage**: Ensure `mvn test` passes in the CI/CD pipeline with a minimum 80% coverage threshold.
