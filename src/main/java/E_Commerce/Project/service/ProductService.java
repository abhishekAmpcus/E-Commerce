package E_Commerce.Project.service;

import E_Commerce.Project.entity.Product;

import java.util.List;

public interface ProductService {

    Product saveProduct(Product product);
    Product getProductById(Long id);
    List<Product> getAllProducts();
    Product updateProduct(Long id, Product product);
    void deleteProduct(Long id);
}
