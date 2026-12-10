# Ticksy — Enterprise Internal Helpdesk & Ticket Routing API (Java / Spring Boot)

A clean, deterministic, production-oriented backend for **Ticksy**, an internal helpdesk and multi-stage ticket routing platform built with **Java 21** and **Spring Boot**.

This project re-architects the original Python/FastAPI Ticksy backend into a modular Spring Boot monolith—eliminating unused AI/RAG dependencies, enforcing SOLID principles, and applying classic design patterns (**Strategy**, **Observer**, **Singleton**, and **Specification**) for maintainability and concurrency safety.

---

## Key Features

* **Multi-Channel Ticket Intake:**
  * REST API ticket creation with validated file attachments (max 5 files × 5 MB, allowlisted extensions).
  * Automated inbound email ingestion via **Microsoft Graph API (Outlook / M365)** and **IMAP** mailboxes with message deduplication (`processed_emails` and partial unique indexing on `email_message_id`).
* **3-Stage Ticket Routing & Atomic Claiming:**
  * Supports `INITIAL_TRIAGE` $\rightarrow$ `DEPARTMENTAL` queue $\rightarrow$ `ASSIGNED` agent $\rightarrow$ `RESOLVED` / `CLOSED` (plus direct `RESOLVED_INITIAL` triage resolution).
  * Uses pessimistic row locking (`SELECT ... FOR UPDATE`) to prevent double-claiming under concurrent agent load.
* **Bidirectional Chat & Email Threading:**
  * Preserves chronological student, agent, and system audit messages in `ticket_threads`.
  * Maintains email chains using RFC 5322 `In-Reply-To` and `References` headers, Microsoft Graph `conversationId`, and subject tag matching (`[Ticket #ID]`), automatically reopening closed or archived tickets when a requester replies.
* **Configurable SLA, Escalation & Soft-Archiving:**
  * Supports global FRT/SLA thresholds (`system_settings`), department TAT overrides (`tat_hours`), and category TAT overrides (`tat_minutes`).
  * Scheduled background tasks automatically escalate priority (`LOW` $\rightarrow$ `MEDIUM` $\rightarrow$ `HIGH`), flag overdue tickets (`is_delayed`), alert Department Managers on SLA breach, and soft-archive resolved/closed tickets (`is_archived`).
* **Role-Based Access Control (RBAC) & Security:**
  * Stateless HS256 JWT authentication with per-request active-user verification and isolated token types (`access`, `email_login`, and single-use `password_reset` via `jti` tracking).
  * Role-scoped queues and dashboards for `ADMIN`, `GENERAL_MANAGER`, `DEPARTMENT_MANAGER`, `WATCHER` (read-only), and `AGENT` (including Stage-1 Initial Support Group agents).

---

## Architecture & Design Principles

### Design Patterns Applied
* **Strategy Pattern:** Pluggable providers for outbound email (`SendGrid` HTTP API vs. `SMTP`), inbound mailbox polling (`Microsoft Graph` vs. `IMAP`), and attachment storage (`AWS S3` vs. local disk fallback).
* **Observer Pattern (Spring Domain Events):** Decouples outbound emails, in-app notifications, and `ticket_activity` audit logs from core ticket transactions using `ApplicationEventPublisher` and `@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)`.
* **Singleton Pattern:** Thread-safe `HikariDataSource` connection pool and stateless Spring `@Service` beans.
* **Specification Pattern:** Composable, RBAC-scoped dynamic filtering for paginated ticket queues (`JpaSpecificationExecutor`).

### Project Structure
```text
src/main/java/com/example/ticksy/
├── config/          # SecurityConfig, JacksonConfig, AsyncConfig, S3Config
├── controller/      # REST controllers under /api/*
├── dto/
│   ├── request/     # Validated incoming request payloads
│   └── response/    # Outgoing API response DTOs
├── entity/          # 12 JPA entities mapped to PostgreSQL
├── enums/           # RoleName, RoutingStage, TicketPriority, TicketStatusName, TicketAction
├── exception/       # Global @RestControllerAdvice exception mapping
├── listener/        # Domain event listeners (emails, notifications, audit trail)
├── repository/      # Spring Data JPA repositories with @EntityGraph & pessimistic locking
├── scheduler/       # @Scheduled background jobs (2m email poll, 5m SLA, 60m auto-archive)
├── security/        # JwtService, JwtAuthenticationFilter, RateLimitFilter
└── service/         # Single-responsibility business services
