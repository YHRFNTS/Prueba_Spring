package mx.edu.utez.Spring.service;

import mx.edu.utez.Spring.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    public ProductService() {
        products.add(new Product(1L, "Laptop", "Laptop de alto rendimiento"));
        products.add(new Product(2L, "Mouse", "Mouse inalámbrico"));
        products.add(new Product(3L, "Teclado", "Teclado mecánico"));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
