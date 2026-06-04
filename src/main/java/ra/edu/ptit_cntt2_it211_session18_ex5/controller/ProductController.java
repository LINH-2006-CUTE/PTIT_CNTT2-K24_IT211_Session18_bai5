package ra.edu.ptit_cntt2_it211_session18_ex5.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.Product;
import ra.edu.ptit_cntt2_it211_session18_ex5.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Product>>> getAllProducts() {
        List<Product> products = productService.getAllProducts();

        ApiDataResponse<List<Product>> response = new ApiDataResponse<>(
                true,
                "Lấy danh sách sản phẩm thành công",
                products,
                HttpStatus.OK
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Product>> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);

        ApiDataResponse<Product> response = new ApiDataResponse<>(
                true,
                "Tìm thấy sản phẩm với ID: " + id,
                product,
                HttpStatus.OK
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Product>> createProduct(@Valid @RequestBody Product product) {
        Product createdProduct = productService.createProduct(product);

        ApiDataResponse<Product> response = new ApiDataResponse<>(
                true,
                "Thêm mới sản phẩm trà sữa thành công",
                createdProduct,
                HttpStatus.CREATED
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Product>> updateProduct(@PathVariable Long id, @Valid @RequestBody Product product) {
        Product updatedProduct = productService.updateProduct(id, product);

        ApiDataResponse<Product> response = new ApiDataResponse<>(
                true,
                "Cập nhật sản phẩm thành công",
                updatedProduct,
                HttpStatus.OK
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<String>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);

        ApiDataResponse<String> response = new ApiDataResponse<>(
                true,
                "Xóa sản phẩm trà sữa thành công!",
                "Đã xóa sản phẩm có ID: " + id,
                HttpStatus.OK
        );

        return ResponseEntity.ok(response);
    }
}