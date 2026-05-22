package br.com.aula.dummyjson.controller;

import br.com.aula.dummyjson.model.ProductSummary;
import br.com.aula.dummyjson.model.ProductWithUserSummary;
import br.com.aula.dummyjson.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * Controller REST.
 *
 * Essa camada recebe as requisições HTTP feitas pelo Postman
 * e chama o Service para executar a regra necessária.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    /*
     * Injeção de dependência via construtor.
     */
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /*
     * Lista produtos.
     *
     * Exemplo no Postman:
     * GET http://localhost:8080/api/products?limit=5&skip=0
     *
     * @RequestParam lê parâmetros da URL.
     */
    @GetMapping
    public ResponseEntity<List<ProductSummary>> listProducts(
            @RequestParam(defaultValue = "5") int limit,
            @RequestParam(defaultValue = "0") int skip
    ) {
        return ResponseEntity.ok(productService.listProducts(limit, skip));
    }

    /*
     * Busca produto por ID.
     *
     * Exemplo:
     * GET http://localhost:8080/api/products/1
     *
     * @PathVariable pega o valor da própria URL.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductSummary> getProductById(
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    /*
     * Junta produto + usuário.
     *
     * Exemplo:
     * GET http://localhost:8080/api/products/1/user/2
     */
    @GetMapping("/{productId}/user/{userId}")
    public ResponseEntity<ProductWithUserSummary> getProductWithUser(
            @PathVariable Integer productId,
            @PathVariable Integer userId
    ) {
        return ResponseEntity.ok(
                productService.getProductWithUser(productId, userId)
        );
    }
}
