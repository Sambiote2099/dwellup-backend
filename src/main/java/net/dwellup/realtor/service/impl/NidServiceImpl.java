package net.dwellup.realtor.service.impl;

import net.dwellup.realtor.dto.NidDTO;
import net.dwellup.realtor.entity.Nid;
import net.dwellup.realtor.mapper.NidMapper;
import net.dwellup.realtor.repository.NidRepository;
import net.dwellup.realtor.service.NidService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NidServiceImpl implements NidService {

    private final NidRepository nidRepository;

    @Autowired
    public NidServiceImpl(NidRepository nidRepository) {
        this.nidRepository = nidRepository;
    }

    @Override
    public NidDTO createNid(NidDTO nidDTO) {
        Nid nid = NidMapper.toEntity(nidDTO);
        Nid savedNid = nidRepository.save(nid);
        return NidMapper.toDto(savedNid);
    }

    @Override
    public List<NidDTO> getAllNids() {
        List<Nid> nids = nidRepository.findAll();
        return nids.stream()
                .map(NidMapper::toDto)
                .toList();
    }

    // Update method signature to accept Long as the nid type
    @Override
    public NidDTO getNidById(Long nid) {
        Optional<Nid> nidEntity = nidRepository.findById(nid);
        return nidEntity.map(NidMapper::toDto).orElse(null);
    }

    // Update method signature to accept Long as the nid type
    @Override
    public NidDTO updateNid(Long nid, NidDTO nidDTO) {
        if (!nidRepository.existsById(nid)) {
            return null;
        }
        Nid nidEntity = NidMapper.toEntity(nidDTO);
        nidEntity.setNid(nid); // Set the nid value explicitly
        Nid updatedNid = nidRepository.save(nidEntity);
        return NidMapper.toDto(updatedNid);
    }

    @Override
    public boolean deleteNid(Long nid) {
        if (nidRepository.existsById(nid)) {
            nidRepository.deleteById(nid);
            return true;
        }
        return false;
    }

    public NidDTO getByUserId(Long userId) {
        return nidRepository.findByUserId(userId)
                .map(nid -> new NidDTO(nid.getNid(), nid.getUserId()))
                .orElseThrow(() -> new RuntimeException("NID not found"));
    }
}
