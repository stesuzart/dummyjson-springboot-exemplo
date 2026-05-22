package br.com.aula.dummyjson.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

/*
 * DTO usado dentro da resposta de usuário.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddressResponse {

    private String city;
    private String state;
    private String country;
}
