package net.dwellup.realtor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportsDTO {
    private Long reportId;
    private Long agentId;
    private Long propertyId;
    private byte[] reportPdf;
    private String timeStamp;
}
