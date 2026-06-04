package ra.edu.ptit_cntt2_it211_session18_ex5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.Order;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.OrderStatus;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.User;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserOrderByCreatedDateDesc(User user);

    @Query("SELECT COUNT(o) > 0 FROM Order o JOIN o.orderItems oi " +
            "WHERE o.user = :user AND oi.product.id = :productId AND o.status = :status")
    boolean hasUserPurchasedProduct(@Param("user") User user,
                                    @Param("productId") Long productId,
                                    @Param("status") OrderStatus status);

    @Query("SELECT SUM(o.totalMoney) FROM Order o " +
            "WHERE o.status = :status AND o.createdDate >= :startDate")
    BigDecimal calculateRevenueFrom(@Param("startDate") LocalDateTime startDate,
                                    @Param("status") OrderStatus status);
}
