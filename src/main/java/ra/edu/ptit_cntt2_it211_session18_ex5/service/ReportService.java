package ra.edu.ptit_cntt2_it211_session18_ex5.service;


import ra.edu.ptit_cntt2_it211_session18_ex5.model.dto.response.RevenueResponse;

public interface ReportService {
    RevenueResponse getRevenueReport(String type);
}
