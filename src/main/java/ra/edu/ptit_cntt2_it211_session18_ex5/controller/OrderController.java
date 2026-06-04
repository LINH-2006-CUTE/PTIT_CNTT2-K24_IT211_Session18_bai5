package ra.edu.ptit_cntt2_it211_session18_ex5.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request.OrderRequest;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.Order;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.OrderStatus;
import ra.edu.ptit_cntt2_it211_session18_ex5.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiDataResponse<Order>> createOrder(@Valid @RequestBody OrderRequest orderRequest) {
        Order order = orderService.createOrder(orderRequest);
        ApiDataResponse<Order> response = new ApiDataResponse<>(
                true, "Đặt hàng trà sữa thành công!", order, HttpStatus.CREATED
        );
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/my")
    public ResponseEntity<ApiDataResponse<List<Order>>> getMyOrderHistory() {
        List<Order> myOrders = orderService.getMyOrderHistory();
        ApiDataResponse<List<Order>> response = new ApiDataResponse<>(
                true, "Lấy lịch sử đơn hàng cá nhân thành công", myOrders, HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Order>>> getAllOrders() {
        List<Order> allOrders = orderService.getAllOrders();
        ApiDataResponse<List<Order>> response = new ApiDataResponse<>(
                true, "Lấy toàn bộ danh sách đơn hàng hệ thống thành công", allOrders, HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ApiDataResponse<Order>> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {
        Order updatedOrder = orderService.updateOrderStatus(id, status);
        ApiDataResponse<Order> response = new ApiDataResponse<>(
                true, "Cập nhật trạng thái đơn hàng thành công", updatedOrder, HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }
}
