package br.com.aula.dummyjson.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/*
 * Model final que junta dados de duas respostas diferentes:
 * - Produto
 * - Usuário
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductWithUserSummary {

    private Integer productId;
    private String productTitle;
    private String category;
    private BigDecimal price;

    private Integer userId;
    private String userName;
    private String userEmail;
    private String userCity;
}
