# 🎫 PulseDesk API



> **API central de gerenciamento de chamados B2B** projetada para estruturar fluxos de suporte técnico, rastreabilidade de atendimento e notificações assíncronas orientadas a eventos.



## 📋 Contexto e Problema de Negócio



A **Vértice Sistemas**, uma software house B2B que mantém sistemas corporativos para cerca de 40 empresas clientes, enfrentava um processo de suporte descentralizado: solicitações chegavam via WhatsApp, e-mail e ligações diretas aos desenvolvedores. Como consequência, incidentes críticos se perdiam, não havia visibilidade sobre quem estava atendendo cada demanda e os clientes careciam de acompanhamento formal sobre a resolução dos problemas.



O **PulseDesk API** resolve esse gargalo centralizando o ciclo de vida dos tickets, impondo regras de negócio estritas, controle de acesso por perfil (RBAC) e integração assíncrona com canais externos.



## 👥 Perfis de Acesso e Regras de Negócio



### Atores do Sistema



* **Cliente (`CLIENT`):** Colaborador de uma empresa atendida. Pode abrir chamados, acompanhar o progresso e visualizar **exclusivamente** os próprios tickets.

* **Técnico (`AGENT`):** Integrante do time de suporte da Vértice. Visualiza a fila completa, assume tickets, conduz transições de status e registra a solução técnica.



### Ciclo de Vida e Máquina de Estados



Todo ticket possui título, descrição, nível de urgência (`LOW`, `MEDIUM`, `HIGH`, `CRITICAL`) e segue um fluxo unidirecional rigoroso:



```text

OPEN ──▶ IN_PROGRESS ──▶ RESOLVED ──▶ CLOSED

```



1. **Estado Inicial:** Todo chamado nasce obrigatoriamente com o status `OPEN`.

2. **Controle de Transição:** Apenas usuários com perfil `AGENT` podem assumir um chamado (`IN_PROGRESS`) ou registrá-lo como solucionado (`RESOLVED`).

3. **Imutabilidade Final:** Chamados marcados como `CLOSED` tornam-se imutáveis — não permitem edições nem novas transições de status.

4. **Eventos Críticos e Notificações:** Abertura de chamados `CRITICAL` ou transição de qualquer ticket para `RESOLVED` disparam eventos assíncronos para notificação de canais externos (plantão técnico via Discord ou sistemas via Webhooks).



## 🛠️ Stack Tecnológica e Engenharia



### Core & Ecossistema Spring



* **Linguagem & Runtime:** Java 25

* **Framework:** Spring Boot (Spring Web, `RestClient`, Spring Data JPA, Spring Security, Spring Cache, Spring Boot Actuator)

* **Validação & Produtividade:** Bean Validation, Lombok, MapStruct

* **Build:** Maven Wrapper (`./mvnw`)



### Persistência, Cache & Mensageria



* **Banco de Dados Relacional:** PostgreSQL + Flyway (versionamento de migrations)

* **Cache Distribuído:** Redis (`Spring Data Redis` com TTL e invalidação estratégica)

* **Mensageria Assíncrona:** RabbitMQ (`Spring for RabbitMQ` com *Retry* e *Dead Letter Queue* — DLQ)



### Infraestrutura, Testes & Qualidade



* **Testes:** JUnit 5, Mockito e Testcontainers

* **Containers & Cloud:** Docker, Docker Compose e Microsoft Azure

* **CI/CD & Documentação:** GitHub Actions, OpenAPI / Swagger e Postman