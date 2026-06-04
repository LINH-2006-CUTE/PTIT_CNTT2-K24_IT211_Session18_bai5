package ra.edu.ptit_cntt2_it211_session18_ex5.service;

import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request.ReviewRequest;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.Review;

import java.util.List;

public interface ReviewService {
    Review createReview(ReviewRequest reviewRequest);
    List<Review> getReviewsByProductId(Long productId);
}
