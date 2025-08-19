package E_Commerce.Project.serviceImpl;

import E_Commerce.Project.entity.Product;
import E_Commerce.Project.repository.ProductRepository;
import E_Commerce.Project.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product getProductById(Long id) {
        Optional<Product> product = productRepository.findById(id);
        return product.orElse(null);
    }

//    @Override
//    public List<Product> getAllProducts() {
//         List<Product> listProduct = productRepository.findAll();
//       for(Product list : listProduct){
//           if(list.getName().equals("Gaming Monitor")){
//               product.setUrl("http://localhost:8080/images/Monitor.jpg");
//           }
//       }
//        return productRepository.findAll();
//    }

    @Override
    public List<Product> getAllProducts() {
        List<Product> products = productRepository.findAll();
        for (Product product : products) {
            if (product.getName() != null) {
                String fileName = product.getName().replaceAll(" ", "") + ".jpg";
                product.setUrl("http://localhost:8081/images/" + fileName);
            }
        }
        return products;
    }

    @Override
    public Product updateProduct(Long id, Product productDetails) {
        Product product = getProductById(id);
        if (product != null) {
            product.setName(productDetails.getName());
            product.setDescription(productDetails.getDescription());
            product.setPrice(productDetails.getPrice());
            product.setQuantity(productDetails.getQuantity());
            return productRepository.save(product);
        }
        return null;
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
