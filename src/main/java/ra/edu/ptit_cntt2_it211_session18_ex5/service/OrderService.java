package ra.edu.ptit_cntt2_it211_session18_ex5.service;

import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request.OrderRequest;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.Order;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.OrderStatus;

import java.util.List;

public interface OrderService {
    Order createOrder(OrderRequest orderRequest);
    List<Order> getMyOrderHistory();
    List<Order> getAllOrders();
    Order updateOrderStatus(Long orderId, OrderStatus status);
}
