package net.dwellup.realtor.service;

import net.dwellup.realtor.dto.ReportsDTO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ReportsService {
    void saveReport(Long agentId, Long propertyId, MultipartFile file, String timeStamp) throws IOException;
    List<ReportsDTO> getAllReports();
    ReportsDTO getReportById(Long reportId);
    ReportsDTO updateReport(Long reportId, ReportsDTO reportsDTO);
    boolean deleteReport(Long reportId);
    List<ReportsDTO> getReportsByAgentId(Long agentId);
}
