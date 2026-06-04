package ra.edu.ptit_cntt2_it211_session18_ex5.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response.RevenueResponse;
import ra.edu.ptit_cntt2_it211_session18_ex5.service.ReportService;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/revenue")
    public ResponseEntity<ApiDataResponse<RevenueResponse>> getRevenueReport(@RequestParam(defaultValue = "month") String type) {
        RevenueResponse report = reportService.getRevenueReport(type);
        ApiDataResponse<RevenueResponse> response = new ApiDataResponse<>(
                true, "Tải dữ liệu báo cáo doanh thu thành công", report, HttpStatus.OK
        );
        return ResponseEntity.ok(response);
    }
}
