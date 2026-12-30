# Gym Management System (Microservices)

Gym management system built with a microservices architecture using **Java 21**, **Spring Boot 4.x**, **Maven**, and **Eureka**.

- **Repository:** https://github.com/saliharais267/gym-microservices-.git
- **Team Invitations:** https://github.com/saliharais267/gym-microservices-/invitations

## Services & Ports

| Service | Port | Responsibility | Main Endpoint |
| :--- | :---: | :--- | :--- |
| `eureka-server` | `8761` | Service Registry | http://localhost:8761 |
| `client-service` | `8081` | Clients Management | http://localhost:8081/clients |
| `subscription-service` | `8082` | Subscriptions Management | http://localhost:8082/subscriptions |
| `coach-service` | `8083` | Coaches & Sessions | http://localhost:8083/coaches |
| `api-gateway` | `8080` | Unified Entry Point | http://localhost:8080 |

## Team Roles

| Member | GitHub | Assigned Services |
| :--- | :--- | :--- |
| **Saliha** | `saliharais267` | `eureka-server`, `client-service`, Repo coordination |
| **Rima** | `siaghirima` | `subscription-service`, Integration with `client-service` |
| **Chourouk** | `Chourouk` | `coach-service`, `api-gateway` |

## How to Run

1. Start `eureka-server` and verify the dashboard at http://localhost:8761
2. Start `client-service`, `subscription-service`, and `coach-service`
3. Start `api-gateway` and confirm all services show status `UP`