package ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class RevenueResponse {
    private String periodType;
    private BigDecimal totalRevenue;
}
