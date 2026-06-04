package ra.edu.ptit_cntt2_it211_session18_ex5.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request.OrderRequest;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.*;
import ra.edu.ptit_cntt2_it211_session18_ex5.repository.OrderRepository;
import ra.edu.ptit_cntt2_it211_session18_ex5.repository.ProductRepository;
import ra.edu.ptit_cntt2_it211_session18_ex5.security.principal.CustomUserDetails;
import ra.edu.ptit_cntt2_it211_session18_ex5.service.OrderService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    private User getCurrentUser() {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        return userDetails.getUser();
    }

    @Override
    @Transactional
    public Order createOrder(OrderRequest orderRequest) {
        User user = getCurrentUser();

        Order order = Order.builder()
                .user(user)
                .createdDate(LocalDateTime.now())
                .status(OrderStatus.PENDING)
                .totalMoney(BigDecimal.ZERO)
                .build();

        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (var itemReq : orderRequest.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy món trà sữa ID: " + itemReq.getProductId()));

            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            total = total.add(itemTotal);

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemReq.getQuantity())
                    .priceBuy(product.getPrice())
                    .build();

            orderItems.add(orderItem);
        }

        order.setTotalMoney(total);
        order.setOrderItems(orderItems);

        return orderRepository.save(order);
    }

    @Override
    public List<Order> getMyOrderHistory() {
        User user = getCurrentUser();
        return orderRepository.findByUserOrderByCreatedDateDesc(user);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    @Transactional
    public Order updateOrderStatus(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng ID: " + orderId));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
