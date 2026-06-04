package ra.edu.ptit_cntt2_it211_session18_ex5.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request.ReviewRequest;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.Review;
import ra.edu.ptit_cntt2_it211_session18_ex5.service.ReviewService;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/reviews")
    public ResponseEntity<ApiDataResponse<Review>> createReview(@Valid @RequestBody ReviewRequest request) {
        Review review = reviewService.createReview(request);
        ApiDataResponse<Review> response = new ApiDataResponse<>(
                true, "Gửi đánh giá sản phẩm thành công", review, HttpStatus.CREATED
        );
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/products/{id}/reviews")
    public ResponseEntity<ApiDataResponse<List<Review>>> getProductReviews(@PathVariable Long id) {
        List<Review> reviews = reviewService.getReviewsByProductId(id);
        ApiDataResponse<List<Review>> response = new ApiDataResponse<>(
                true, "Lấy danh sách đánh giá sản phẩm thành công", reviews, HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }
}
