package br.com.aula.dummyjson;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * Classe principal da aplicação Spring Boot.
 *
 * Quando executamos o main, o Spring sobe um servidor web embutido
 * e começa a escutar requisições HTTP.
 */
@SpringBootApplication
public class DummyJsonApplication {

    public static void main(String[] args) {
        SpringApplication.run(DummyJsonApplication.class, args);
    }
}
