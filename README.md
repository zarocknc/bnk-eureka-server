# bnk-eureka-server

Service Discovery de la plataforma **BNK** (Part II), basado en **Netflix Eureka**.
Permite que los microservicios de negocio se registren y se localicen entre sí por
nombre lógico, sin direcciones hardcodeadas.

## Stack

| Capa            | Coordinate                                                      |
|-----------------|-----------------------------------------------------------------|
| Java            | OpenJDK 17 LTS                                                  |
| Build           | Maven 3.9.x                                                     |
| Parent POM      | `org.springframework.boot:spring-boot-starter-parent:4.1.0`     |
| Spring Cloud    | `spring-cloud-dependencies:2025.1.2` (Oakwood)                  |
| Discovery       | `spring-cloud-starter-netflix-eureka-server`                    |
| Config          | `spring-cloud-starter-config` (bootstraps desde Config Server)  |
| Observabilidad  | `spring-boot-starter-actuator`                                  |

## Configuración

Este servicio **arranca vía Config Server** (`spring.cloud.config.import`). La
configuración operativa (puerto `8761`, flags de Eureka, self-preservation, logging)
vive en `bnk-config-repo/bnk-eureka-server.yml`.

Claves relevantes (definidas en `bnk-config-repo`):

- `eureka.client.register-with-eureka: false` — no se registra a sí mismo.
- `eureka.client.fetch-registry: false` — no descarga el registro (es el server).
- `eureka.server.enable-self-preservation: false` — self-preservation deshabilitada (dev).

## Build & run

```bash
# Empaquetar (sin tests)
mvn -q -B -DskipTests clean package

# Ejecutar tests
mvn -B test

# Ejecutar localmente (requiere Config Server en :8888)
java -jar target/bnk-eureka-server-1.0.0.jar
```

## Dashboard

- **Eureka dashboard**: <http://localhost:8761>
- **Health**: `http://localhost:8761/actuator/health`
