package net.dwellup.realtor.repository;

import net.dwellup.realtor.entity.Reports;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportsRepository extends JpaRepository<Reports, Long> {
    List<Reports> findByAgentId(Long agentId);
}