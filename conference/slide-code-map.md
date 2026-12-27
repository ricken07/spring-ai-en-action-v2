# P0-A — Slide → Code → Test → Preuve

| Slide | Concept | Source | Test | Statut |
|---|---|---|---|---|
| 2–3 | Spring Boot existant | `refund-application/OrderService.java` | ApplicationSmokeTest | Test JUnit (`mvn verify`) |
| 7 | Validation métier indépendante du LLM | `refund-application/EligibilityService.java` | ApplicationSmokeTest | Test JUnit (`mvn verify`) |
| 18 | Contrôle d'autorisation | `refund-application/OrderService#getAuthorized` | ApplicationSmokeTest | Test JUnit (`mvn verify`) |
| 22 | Workflow déterministe | `refund-application/RefundService#prepareDraft` | ApplicationSmokeTest | Test JUnit (`mvn verify`) |

**Attention** : aucune preuve ChatClient/RAG/MCP ou appel à un modèle n'est encore produite.
