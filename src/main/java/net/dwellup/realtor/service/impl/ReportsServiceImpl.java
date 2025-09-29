package net.dwellup.realtor.service.impl;

import net.dwellup.realtor.dto.ReportsDTO;
import net.dwellup.realtor.entity.Reports;
import net.dwellup.realtor.mapper.ReportsMapper;
import net.dwellup.realtor.repository.PropertyRepository;
import net.dwellup.realtor.repository.ReportsRepository;
import net.dwellup.realtor.repository.UserRepository;
import net.dwellup.realtor.service.ReportsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReportsServiceImpl implements ReportsService {

    private final ReportsRepository reportsRepository;
    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;

    @Autowired
    public ReportsServiceImpl(ReportsRepository reportsRepository,
                              UserRepository userRepository,
                              PropertyRepository propertyRepository) {
        this.reportsRepository = reportsRepository;
        this.userRepository = userRepository;
        this.propertyRepository = propertyRepository;
    }

    @Override
    @Transactional
    public void saveReport(Long agentId, Long propertyId, MultipartFile file, String timeStamp) throws IOException {
        if (!userRepository.existsById(agentId)) {
            throw new RuntimeException("Agent not found with id: " + agentId);
        }
        if (!propertyRepository.existsById(propertyId)) {
            throw new RuntimeException("Property not found with id: " + propertyId);
        }

        Reports report = new Reports();
        report.setAgentId(agentId);
        report.setPropertyId(propertyId);
        report.setReportPdf(file.getBytes());
        report.setTimeStamp(timeStamp); // Store as String

        reportsRepository.save(report);
    }


    @Override
    public List<ReportsDTO> getAllReports() {
        List<Reports> reports = reportsRepository.findAll();
        return reports.stream()
                .map(ReportsMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ReportsDTO getReportById(Long reportId) {
        Optional<Reports> report = reportsRepository.findById(reportId);
        return report.map(ReportsMapper::toDto).orElse(null);
    }

    @Override
    public ReportsDTO updateReport(Long reportId, ReportsDTO reportsDTO) {
        if (!reportsRepository.existsById(reportId)) {
            return null;
        }
        Reports report = ReportsMapper.toEntity(reportsDTO);
        report.setReportId(reportId);
        Reports updatedReport = reportsRepository.save(report);
        return ReportsMapper.toDto(updatedReport);
    }

    @Override
    public boolean deleteReport(Long reportId) {
        if (reportsRepository.existsById(reportId)) {
            reportsRepository.deleteById(reportId);
            return true;
        }
        return false;
    }

    public List<ReportsDTO> getReportsByAgentId(Long agentId) {
        return reportsRepository.findByAgentId(agentId)
                .stream()
                .map(ReportsMapper::toDto)
                .collect(Collectors.toList());
    }
}
