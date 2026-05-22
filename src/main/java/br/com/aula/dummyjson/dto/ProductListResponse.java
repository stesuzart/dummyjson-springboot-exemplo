package br.com.aula.dummyjson.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

/*
 * DTO wrapper da listagem da DummyJSON.
 *
 * A API não retorna uma lista direta.
 * Ela retorna:
 * {
 *   "products": [],
 *   "total": 100,
 *   "skip": 0,
 *   "limit": 10
 * }
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductListResponse {

    private List<ProductResponse> products;
    private Integer total;
    private Integer skip;
    private Integer limit;
}
