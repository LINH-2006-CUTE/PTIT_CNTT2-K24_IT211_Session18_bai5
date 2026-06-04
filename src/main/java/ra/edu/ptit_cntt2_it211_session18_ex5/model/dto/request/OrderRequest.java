package ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    @NotEmpty(message = "Đơn hàng phải có ít nhất một sản phẩm")
    private List<CartItemRequest> items;
}
