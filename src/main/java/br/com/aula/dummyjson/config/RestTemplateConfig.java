package br.com.aula.dummyjson.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/*
 * Classe de configuração do projeto.
 *
 * Em aplicações Spring Boot, usamos classes com @Configuration
 * para declarar objetos que o Spring deve criar e gerenciar.
 *
 * Neste caso, queremos criar um RestTemplate.
 *
 * RestTemplate é uma classe do Spring utilizada para fazer chamadas HTTP
 * para APIs externas.
 *
 * Fluxo:
 * Postman -> Controller -> Service -> RestTemplate -> DummyJSON
 */
@Configuration
public class RestTemplateConfig {

    /*
     * @Bean indica que o método abaixo cria um objeto gerenciado pelo Spring.
     *
     * Ou seja:
     * o Spring cria o RestTemplate e depois injeta esse objeto nas classes
     * que precisarem dele.
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
