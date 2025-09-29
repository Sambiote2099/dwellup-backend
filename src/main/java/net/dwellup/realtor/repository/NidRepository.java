package net.dwellup.realtor.repository;

import net.dwellup.realtor.entity.Nid;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NidRepository extends JpaRepository<Nid, Long> {
    boolean existsByNid(Long nid);
    Optional<Nid> findByUserId(Long userId);
}