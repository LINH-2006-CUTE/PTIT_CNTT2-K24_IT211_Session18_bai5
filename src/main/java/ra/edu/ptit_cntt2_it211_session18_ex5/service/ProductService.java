package ra.edu.ptit_cntt2_it211_session18_ex5.service;

import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(Long id);
    Product createProduct(Product product);
    Product updateProduct(Long id, Product productDetails);
    void deleteProduct(Long id);
}
