package net.dwellup.realtor.mapper;

import net.dwellup.realtor.dto.ReportsDTO;
import net.dwellup.realtor.entity.Reports;

public class ReportsMapper {

    public static ReportsDTO toDto(Reports reports) {
        if (reports == null) {
            return null;
        }

        return ReportsDTO.builder()
                .reportId(reports.getReportId())
                .agentId(reports.getAgentId())
                .propertyId(reports.getPropertyId())
                .reportPdf(reports.getReportPdf())
                .timeStamp(reports.getTimeStamp())
                .build();
    }

    public static Reports toEntity(ReportsDTO reportsDTO) {
        if (reportsDTO == null) {
            return null;
        }

        Reports reports = new Reports();
        reports.setReportId(reportsDTO.getReportId());
        reports.setAgentId(reportsDTO.getAgentId());
        reports.setPropertyId(reportsDTO.getPropertyId());
        reports.setReportPdf(reportsDTO.getReportPdf());
        reports.setTimeStamp(reportsDTO.getTimeStamp());
        return reports;
    }
}
