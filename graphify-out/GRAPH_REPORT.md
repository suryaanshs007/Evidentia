# Graph Report - graphify-2d3617  (2026-10-30)

## Corpus Check
- Corpus is ~17,352 words - fits in a single context window. You may not need a graph.

## Summary
- 470 nodes · 1038 edges · 28 communities (16 shown, 12 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 65 edges (avg confidence: 0.86)
- Token cost: 339,501 input · 0 output

## Community Hubs (Navigation)
- Document Hashing & AI Services
- Spring Security & Auth
- Web3j Blockchain Registry
- JPA Entities & Models
- Architecture & README Concepts
- Django Project Bootstrap
- Dashboard Templates & Layout
- Spring API Client Errors
- Django Views & Routing
- Cases & Audit Log Views
- Spring Data Repositories
- API Client Document Reads
- Evidentia Mind Screenshot
- Document Deletion Flow
- Document Upload Flow
- Admin Login Screenshot
- Spring Boot Tests
- Spring Boot Entry Point
- Django App Config
- AI Analysis View
- Solidity Compiler Package
- Fresco Background Theme
- Maven Project Artifact

## God Nodes (most connected - your core abstractions)
1. `User` - 37 edges
2. `DocumentRecord` - 21 edges
3. `AiAnalysisService` - 21 edges
4. `DocumentService` - 20 edges
5. `AuditLog` - 16 edges
6. `BlockchainService` - 15 edges
7. `AiAnalysisResponse` - 15 edges
8. `base.html (Dashboard base layout)` - 15 edges
9. `DocumentController` - 14 edges
10. `DocumentResponse` - 14 edges

## Surprising Connections (you probably didn't know these)
- `Document Upload (single transaction file+metadata+audit)` --semantically_similar_to--> `DocumentService.upload()`  [INFERRED] [semantically similar]
  spring-boot-service/README.md → README.md
- `HTTP Basic Authentication` --semantically_similar_to--> `Basic Auth login token (simplification)`  [INFERRED] [semantically similar]
  spring-boot-service/README.md → README.md
- `Role-filtered Document Listing/View` --implements--> `Role Based Access Control (OFFICER/ADMIN)`  [INFERRED]
  spring-boot-service/README.md → README.md
- `DMS Spring Boot Service README` --references--> `Spring Boot Service (system of record)`  [INFERRED]
  spring-boot-service/README.md → README.md
- `DMS Django Dashboard README` --references--> `Django Dashboard (reporting/oversight layer)`  [INFERRED]
  django-service/README.md → README.md

## Import Cycles
- None detected.

## Hyperedges (group relationships)
- **Full-lifecycle tamper protection (pre-upload watcher, on-chain hash, auto-restore)** — readme_pre_upload_tamper_detection, readme_on_chain_tamper_evidence, readme_post_tamper_recovery, readme_verify_endpoint, readme_documentservice_upload [EXTRACTED 1.00]
- **Audit trail event types** — readme_audit_trail, readme_auto_restored_audit, readme_pre_upload_tamper_detected_audit, readme_ai_document_analysis [EXTRACTED 1.00]
- **On-chain hash anchoring stack** — readme_ganache, readme_documentregistry_contract, readme_web3j, readme_sha3_hash, readme_storedocumenthash, readme_getdocumentrecord [EXTRACTED 1.00]
- **Dashboard document lifecycle (list, upload, edit, delete, analyze)** — django_service_dashboard_templates_dashboard_document_list, django_service_dashboard_templates_dashboard_upload_document, django_service_dashboard_templates_dashboard_edit_document, django_service_dashboard_templates_dashboard_delete_document_confirm, django_service_dashboard_templates_dashboard_document_analysis [EXTRACTED 1.00]
- **Views rendering audit entries** — django_service_dashboard_templates_dashboard_audit_log, django_service_dashboard_templates_dashboard_case_detail, django_service_dashboard_templates_dashboard_case_registry, django_service_dashboard_templates_dashboard_hub [INFERRED 0.95]
- **Evidentia Mind AI analysis output sections** — images_evidentiamind_document_summary, images_evidentiamind_key_dates, images_evidentiamind_key_parties, images_evidentiamind_rerun_analysis [EXTRACTED 1.00]

## Communities (28 total, 12 thin omitted)

### Community 0 - "Document Hashing & AI Services"
Cohesion: 0.07
Nodes (13): DocumentResponse, DocumentRecord, Role, ADMIN, OFFICER, User, DocumentRecordRepository, AiAnalysisService (+5 more)

### Community 1 - "Spring Security & Auth"
Cohesion: 0.09
Nodes (8): SecurityConfig, AiAnalysisController, AuditLogController, AuthController, CaseController, DocumentController, CaseSummaryResponse, UserRepository

### Community 2 - "Web3j Blockchain Registry"
Cohesion: 0.06
Nodes (6): BlockchainConfig, BlockchainService, TypeReference<Address>, TypeReference<Bytes32>, TypeReference<Uint256>, TypeReference<Utf8String>

### Community 3 - "JPA Entities & Models"
Cohesion: 0.13
Nodes (14): AiAnalysisResponse, FlaggedClause, KeyDate, KeyParty, AuditLogResponse, CandidateHashRequest, LoginRequest, LoginResponse (+6 more)

### Community 4 - "Architecture & README Concepts"
Cohesion: 0.06
Nodes (36): Dashboard Pages (case overview, case detail, documents, audit log), DMS Django Dashboard README, Restricted Notice for OFFICER on ADMIN pages, Session-based Login via Spring Boot, Django service requirements.txt, Django 6.1, requests 2.34.2, AI-powered Single-Document Analysis (Evidentia Mind) (+28 more)

### Community 5 - "Django Project Bootstrap"
Cohesion: 0.08
Nodes (3): main(), IntakeHandler, sha256_of_file()

### Community 6 - "Dashboard Templates & Layout"
Cohesion: 0.17
Nodes (24): audit_log.html (Audit Log page), Audit entry fields (performedAt, action, performedBy, documentId, caseId), base.html (Dashboard base layout), Dashboard CSS design tokens (:root / data-theme=light), Dashboard top navigation (Home, Case Registry, Documents, Audit Log), ADMIN-restricted data notice, USE_STUB_API stub data notice, Light/dark theme toggle (localStorage evidentia-theme) (+16 more)

### Community 7 - "Spring API Client Errors"
Cohesion: 0.13
Nodes (9): analyze_document(), login(), _put_json(), SpringBootAPIError, SpringBootAuthError, SpringBootPermissionError, update_document(), edit_document() (+1 more)

### Community 9 - "Cases & Audit Log Views"
Cohesion: 0.17
Nodes (8): _filter_audit_log(), get_audit_log(), get_cases(), spring_login_required(), audit_log(), case_detail(), case_registry(), hub()

### Community 10 - "Spring Data Repositories"
Cohesion: 0.21
Nodes (3): AiInsightRepository, AuditLogRepository, CandidateHashRepository

### Community 11 - "API Client Document Reads"
Cohesion: 0.21
Nodes (5): _filter_documents(), _get(), get_case_detail(), get_documents(), verify_document()

### Community 12 - "Evidentia Mind Screenshot"
Cohesion: 0.22
Nodes (11): EvidentiaMind.png (Evidentia Mind analysis screenshot), ADMIN Role Session, Dark Theme Toggle (Gold-accent UI), AI Document Summary, Evidentia Mind (AI Document Analysis Page), Key Dates Extraction (Date + Context), Key Parties Extraction (Name + Context), Multilingual (Kannada) Document Analysis (+3 more)

### Community 14 - "Document Deletion Flow"
Cohesion: 0.33
Nodes (3): _delete(), delete_document(), delete_document()

### Community 15 - "Document Upload Flow"
Cohesion: 0.33
Nodes (3): _post_multipart(), upload_document(), upload_document()

### Community 16 - "Admin Login Screenshot"
Cohesion: 0.40
Nodes (4): Evidentia Admin Login Page (screenshot), Evidentia Brand Mark (gold E logo + serif italic wordmark), Username/Password Login Form, Dark/Light Theme Toggle

### Community 21 - "Solidity Compiler Package"
Cohesion: 0.67
Nodes (3): solc, dependencies, solc@^0.8.19

## Knowledge Gaps
- **25 isolated node(s):** `com.sih26190:dms`, `OFFICER`, `ADMIN`, `SIH26190 Problem Statement (NCRB legal/investigation documents)`, `OpenRouter LLM API` (+20 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 140 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **12 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `User` connect `Document Hashing & AI Services` to `Spring Security & Auth`, `Spring Data Repositories`, `JPA Entities & Models`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **What connects `com.sih26190:dms`, `OFFICER`, `ADMIN` to the rest of the system?**
  _25 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Document Hashing & AI Services` be split into smaller, more focused modules?**
  _Cohesion score 0.07023705004389816 - nodes in this community are weakly interconnected._
- **Why does `BlockchainService` connect `Web3j Blockchain Registry` to `Document Hashing & AI Services`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `Spring Security & Auth` be split into smaller, more focused modules?**
  _Cohesion score 0.0903954802259887 - nodes in this community are weakly interconnected._
- **Why does `Django-Spring Boot REST API Contract` connect `Architecture & README Concepts` to `API Client Document Reads`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `Web3j Blockchain Registry` be split into smaller, more focused modules?**
  _Cohesion score 0.05551020408163265 - nodes in this community are weakly interconnected._