package ra.edu.ptit_cntt2_it211_session18_ex5.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request.ReviewRequest;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.OrderStatus;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.Product;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.Review;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.User;
import ra.edu.ptit_cntt2_it211_session18_ex5.repository.OrderRepository;
import ra.edu.ptit_cntt2_it211_session18_ex5.repository.ProductRepository;
import ra.edu.ptit_cntt2_it211_session18_ex5.repository.ReviewRepository;
import ra.edu.ptit_cntt2_it211_session18_ex5.security.principal.CustomUserDetails;
import ra.edu.ptit_cntt2_it211_session18_ex5.service.ReviewService;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    private User getCurrentUser() {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        return userDetails.getUser();
    }

    @Override
    @Transactional
    public Review createReview(ReviewRequest reviewRequest) {
        User user = getCurrentUser();

        Product product = productRepository.findById(reviewRequest.getProductId())
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại để đánh giá!"));

        boolean hasPurchased = orderRepository.hasUserPurchasedProduct(user, reviewRequest.getProductId(), OrderStatus.COMPLETED);
        if (!hasPurchased) {
            throw new RuntimeException("Bạn không thể đánh giá sản phẩm này vì chưa từng mua hoặc đơn hàng chưa hoàn thành thành công!");
        }

        Review review = Review.builder()
                .user(user)
                .product(product)
                .rating(reviewRequest.getRating())
                .comment(reviewRequest.getComment())
                .createdDate(LocalDateTime.now())
                .build();

        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getReviewsByProductId(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại!"));
        return reviewRepository.findByProductOrderByCreatedDateDesc(product);
    }
}
