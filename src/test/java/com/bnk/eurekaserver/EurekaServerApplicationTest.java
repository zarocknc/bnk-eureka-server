package com.bnk.eurekaserver;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

/**
 * Prueba de arranque del contexto de la aplicación.
 *
 * <p>Deshabilita Config Server y la auto-registración/descarga del registro para
 * que el test no dependa de servicios externos. El cliente Eureka se mantiene
 * habilitado porque {@code EurekaServerAutoConfiguration} requiere el bean
 * {@code ApplicationInfoManager} que este aporta. Solo verifica que el
 * {@code ApplicationContext} carga correctamente.</p>
 */
@SpringBootTest
@TestPropertySource(properties = {
        "server.port=0",
        "eureka.client.register-with-eureka=false",
        "eureka.client.fetch-registry=false",
        "spring.cloud.config.enabled=false"
})
class EurekaServerApplicationTest {

    @Test
    void contextLoads() {
        // El contexto carga: la anotación @SpringBootTest ya valida el arranque.
    }
}
