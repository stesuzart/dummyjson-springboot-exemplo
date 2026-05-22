package br.com.aula.dummyjson.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.math.BigDecimal;

/*
 * DTO que representa a resposta da API externa:
 * GET https://dummyjson.com/products/{id}
 *
 * DTO significa Data Transfer Object.
 * Ele transporta dados entre sistemas.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductResponse {

    private Integer id;
    private String title;
    private String description;
    private String category;
    private BigDecimal price;
    private Double rating;
    private Integer stock;
    private String availabilityStatus;
}
