package br.com.aula.dummyjson.service;

import br.com.aula.dummyjson.dto.ProductListResponse;
import br.com.aula.dummyjson.dto.ProductResponse;
import br.com.aula.dummyjson.dto.UserResponse;
import br.com.aula.dummyjson.model.ProductSummary;
import br.com.aula.dummyjson.model.ProductWithUserSummary;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/*
 * Camada de serviço.
 *
 * O Service concentra as regras da aplicação.
 *
 * Aqui fazemos:
 * - chamada para API externa
 * - transformação de DTO para Model
 * - junção de dados de endpoints diferentes
 */
@Service
public class ProductService {

    private static final String BASE_URL = "https://dummyjson.com";

    private final RestTemplate restTemplate;

    /*
     * Injeção de dependência via construtor.
     *
     * O Spring encontra o @Bean RestTemplate na classe RestTemplateConfig
     * e injeta automaticamente aqui.
     */
    public ProductService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /*
     * Lista produtos da DummyJSON usando limit e skip.
     *
     * Exemplo:
     * GET https://dummyjson.com/products?limit=5&skip=0
     */
    public List<ProductSummary> listProducts(int limit, int skip) {
        String url = BASE_URL + "/products?limit=" + limit + "&skip=" + skip;

        ProductListResponse response =
                restTemplate.getForObject(url, ProductListResponse.class);

        if (response == null || response.getProducts() == null) {
            throw new RuntimeException("Não foi possível buscar produtos.");
        }

        return response.getProducts()
                .stream()
                .map(this::toProductSummary)
                .toList();
    }

    /*
     * Busca um produto pelo ID.
     */
    public ProductSummary getProductById(Integer id) {
        ProductResponse response = getProductResponseById(id);
        return toProductSummary(response);
    }

    /*
     * Junta duas respostas externas:
     * - /products/{productId}
     * - /users/{userId}
     */
    public ProductWithUserSummary getProductWithUser(Integer productId, Integer userId) {
        ProductResponse product = getProductResponseById(productId);
        UserResponse user = getUserResponseById(userId);

        String userName = user.getFirstName() + " " + user.getLastName();

        String city = null;
        if (user.getAddress() != null) {
            city = user.getAddress().getCity();
        }

        return new ProductWithUserSummary(
                product.getId(),
                product.getTitle(),
                product.getCategory(),
                product.getPrice(),
                user.getId(),
                userName,
                user.getEmail(),
                city
        );
    }

    private ProductResponse getProductResponseById(Integer id) {
        try {
            String url = BASE_URL + "/products/" + id;
            ProductResponse response =
                    restTemplate.getForObject(url, ProductResponse.class);

            if (response == null) {
                throw new RuntimeException("Produto não encontrado.");
            }

            return response;
        } catch (HttpClientErrorException.NotFound exception) {
            throw new RuntimeException("Produto não encontrado na DummyJSON.");
        }
    }

    private UserResponse getUserResponseById(Integer id) {
        try {
            String url = BASE_URL + "/users/" + id;
            UserResponse response =
                    restTemplate.getForObject(url, UserResponse.class);

            if (response == null) {
                throw new RuntimeException("Usuário não encontrado.");
            }

            return response;
        } catch (HttpClientErrorException.NotFound exception) {
            throw new RuntimeException("Usuário não encontrado na DummyJSON.");
        }
    }

    /*
     * Transforma DTO em Model.
     *
     * DTO: resposta da API externa.
     * Model: resposta da nossa aplicação.
     */
    private ProductSummary toProductSummary(ProductResponse response) {
        return new ProductSummary(
                response.getId(),
                response.getTitle(),
                response.getCategory(),
                response.getPrice(),
                response.getRating(),
                response.getStock(),
                response.getAvailabilityStatus()
        );
    }
}
