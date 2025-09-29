package net.dwellup.realtor.mapper;

import net.dwellup.realtor.dto.NidDTO;
import net.dwellup.realtor.entity.Nid;

public class NidMapper {

    public static NidDTO toDto(Nid nid) {
        if (nid == null) {
            return null;
        }
        return NidDTO.builder()
                .nid(nid.getNid())
                .userId(nid.getUserId())
                .build();
    }

    public static Nid toEntity(NidDTO nidDTO) {
        if (nidDTO == null) {
            return null;
        }
        Nid nid = new Nid();
        nid.setNid(nidDTO.getNid());
        nid.setUserId(nidDTO.getUserId());
        return nid;
    }
}
