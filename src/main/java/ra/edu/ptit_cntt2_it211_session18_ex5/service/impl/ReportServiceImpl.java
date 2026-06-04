package ra.edu.ptit_cntt2_it211_session18_ex5.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response.RevenueResponse;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.entity.OrderStatus;
import ra.edu.ptit_cntt2_it211_session18_ex5.repository.OrderRepository;
import ra.edu.ptit_cntt2_it211_session18_ex5.service.ReportService;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final OrderRepository orderRepository;

    @Override
    public RevenueResponse getRevenueReport(String type) {
        LocalDateTime startDate;
        LocalDateTime now = LocalDateTime.now();

        switch (type.trim().toLowerCase()) {
            case "day":
                startDate = now.toLocalDate().atStartOfDay();
                break;
            case "month":
                startDate = now.withDayOfMonth(1).toLocalDate().atStartOfDay();
                break;
            case "year":
                startDate = now.withDayOfYear(1).toLocalDate().atStartOfDay();
                break;
            default:
                throw new IllegalArgumentException("Loại thống kê báo cáo không hợp lệ! Vui lòng chọn day, month hoặc year.");
        }

        BigDecimal revenue = orderRepository.calculateRevenueFrom(startDate, OrderStatus.COMPLETED);

        if (revenue == null) {
            revenue = BigDecimal.ZERO;
        }

        return new RevenueResponse(type.toUpperCase(), revenue);
    }
}
