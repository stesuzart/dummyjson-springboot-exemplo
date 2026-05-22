package br.com.aula.dummyjson.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/*
 * Model final da nossa aplicação.
 *
 * Representa a resposta que queremos devolver para o Postman.
 * Não precisa ter todos os campos da API externa.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductSummary {

    private Integer id;
    private String title;
    private String category;
    private BigDecimal price;
    private Double rating;
    private Integer stock;
    private String availabilityStatus;
}
