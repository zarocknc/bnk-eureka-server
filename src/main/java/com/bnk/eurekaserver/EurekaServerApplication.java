package com.bnk.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Punto de entrada del Service Discovery de la plataforma BNK.
 *
 * <p>Habilita el servidor Eureka (Part II) para que los microservicios de negocio
 * se registren y se localicen entre sí por nombre lógico, sin depender de
 * direcciones hardcodeadas.</p>
 *
 * <ul>
 *   <li>Puerto por defecto: 8761 (ver {@code bnk-eureka-server.yml} en bnk-config-repo).</li>
 *   <li>No se registra a sí mismo ni descarga el registro ({@code register-with-eureka=false},
 *       {@code fetch-registry=false}): es el propio servidor.</li>
 *   <li>Self-preservation deshabilitada en desarrollo.</li>
 * </ul>
 *
 * <p>El arranque se hace vía Config Server ({@code spring.cloud.config.import}), por lo que
 * la config operativa vive en el repo {@code bnk-config-repo} y no en este proyecto.</p>
 *
 * @author BNK infra-builder
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {

    /**
     * Método {@code main} que levanta el servidor Eureka.
     *
     * @param args argumentos de línea de comandos (no usados)
     */
    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}
