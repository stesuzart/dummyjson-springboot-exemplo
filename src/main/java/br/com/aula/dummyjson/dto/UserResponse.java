package br.com.aula.dummyjson.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

/*
 * DTO que representa a resposta da API externa:
 * GET https://dummyjson.com/users/{id}
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserResponse {

    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private AddressResponse address;
}
