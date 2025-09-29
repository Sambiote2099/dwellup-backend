package net.dwellup.realtor.service;

import net.dwellup.realtor.dto.NidDTO;

import java.util.List;

public interface NidService {
    NidDTO createNid(NidDTO nidDTO);
    List<NidDTO> getAllNids();

    // Update method signatures to accept Long as the nid type
    NidDTO getNidById(Long nid);
    NidDTO updateNid(Long nid, NidDTO nidDTO);
    boolean deleteNid(Long nid);
    NidDTO getByUserId(Long userId);

}
