package net.dwellup.realtor.controller;

import net.dwellup.realtor.dto.ReportsDTO;
import net.dwellup.realtor.service.ReportsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "http://localhost:3000")
public class ReportsController {

    private final ReportsService reportsService;

    @Autowired
    public ReportsController(ReportsService reportsService) {
        this.reportsService = reportsService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> createReport(
            @RequestParam Long agentId,
            @RequestParam Long propertyId,
            @RequestParam("reportPdf") MultipartFile file,
            @RequestParam String timeStamp // <- Add this line
    ) {
        try {
            reportsService.saveReport(agentId, propertyId, file, timeStamp);
            return ResponseEntity.ok("Report uploaded successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Upload failed: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<ReportsDTO>> getReports(@RequestParam(required = false) Long agentId) {
        List<ReportsDTO> reports;
        if (agentId != null) {
            reports = reportsService.getReportsByAgentId(agentId);
        } else {
            reports = reportsService.getAllReports();
        }
        return ResponseEntity.ok(reports);
    }

    @GetMapping("/{reportId}")
    public ResponseEntity<ReportsDTO> getReportById(@PathVariable Long reportId) {
        ReportsDTO report = reportsService.getReportById(reportId);
        return ResponseEntity.ok(report);
    }

    @PutMapping("/{reportId}")
    public ResponseEntity<ReportsDTO> updateReport(@PathVariable Long reportId,
                                                   @RequestBody ReportsDTO reportsDTO) {
        ReportsDTO updated = reportsService.updateReport(reportId, reportsDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{reportId}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long reportId) {
        boolean deleted = reportsService.deleteReport(reportId);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/download/{reportId}")
    public ResponseEntity<byte[]> viewReportPdf(@PathVariable Long reportId) {
        ReportsDTO report = reportsService.getReportById(reportId);
        if (report == null || report.getReportPdf() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=report_" + reportId + ".pdf")
                .body(report.getReportPdf());
    }

}
