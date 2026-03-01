# DigiMetalService Project Documentation
## (Consolidated Reference)

---

## 1. Project Overview
DigiMetalService is a professional Spring Boot 3 microservice designed to serve as a middleware between the Dhani Wallet platform and Digital Metal providers (such as Augmont and SafeGold). It abstracts provider-specific API logic using the Strategy Pattern, allowing for smooth multi-provider support with zero code changes in the calling layer.

---

## 2. Technical Stack
- **Framework**: Spring Boot 3.5.7
- **Language**: Java 17
- **Client**: Spring RestClient (Synchronous API interaction)
- **Caching**: Redis (Distributed token store for multi-instance support)
- **Documentation**: OpenAPI 3.0 (Swagger UI)
- **AOP**: AspectJ for request/response logging and performance auditing.
- **Build Tool**: Maven

---

## 3. Core Features
### 3.1 Abstraction Layer
The service uses a `MetalProvider` interface to define all core operations:
- Authentication & Token Management
- Master Data (Rates, City, State lists)
- User Profile, KYC, Bank, and Address Management
- Transactions (Buy, Sell, Redeem, Transfer, Withdraw)
- Passbook and Invoice Retrieval

### 3.2 Security & Compliance
- **PII Data Masking**: All sensitive user information (PAN, Aadhar, Mobile, Email) is intercepted via AOP and masked before being logged.
- **Distributed Token Caching**: Uses a central Redis store with a 23-hour TTL to share access tokens between server instances and respect provider rate limits.
- **Unified Error Handling**: A centralized Global Exception Handler ensures all API failures return a standardized, safe JSON response structure.

### 3.3 Performance Monitoring
- **API Execution Timing**: Every upstream provider call is timed and logged via a professional AOP interceptor to track vendor performance.

---

## 4. API Reference (Core Endpoints)

### 4.1 Master Data: Get Live Rates
- **GET** `/api/v1/digimetal/master-data/rates`
- Returns buy/sell rates for Gold and Silver.

### 4.2 User Management: Create User
- **POST** `/api/v1/digimetal/users/create`
- Onboards a new user to the metal platform.

### 4.3 Transactions: Buy Metal
- **POST** `/api/v1/digimetal/transactions/buy`
- Executes a metal purchase against the user balance.

---

## 5. Release Notes (v1.0.0)
- Initial release with full Augmont Sandbox integration.
- Implemented modern RestClient for all HTTP communications.
- Integrated professionally masked logs and execution timers.
- Resolved Java 25 compiler/Lombok compatibility (Targeting Java 17).
