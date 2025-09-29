package net.dwellup.realtor.controller;

import net.dwellup.realtor.dto.NidDTO;
import net.dwellup.realtor.service.NidService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nids")
@CrossOrigin(origins = "http://localhost:3000")
public class NidController {

    private final NidService nidService;

    @Autowired
    public NidController(NidService nidService) {
        this.nidService = nidService;
    }

    @PostMapping
    public ResponseEntity<NidDTO> createNid(@RequestBody NidDTO nidDTO) {
        NidDTO created = nidService.createNid(nidDTO);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<NidDTO>> getAllNids() {
        List<NidDTO> nids = nidService.getAllNids();
        return ResponseEntity.ok(nids);
    }

    @GetMapping("/{nid}")
    public ResponseEntity<NidDTO> getNidById(@PathVariable Long nid) {
        NidDTO found = nidService.getNidById(nid);
        return ResponseEntity.ok(found);
    }

    @PutMapping("/{nid}")
    public ResponseEntity<NidDTO> updateNid(@PathVariable Long nid,
                                            @RequestBody NidDTO nidDTO) {
        NidDTO updated = nidService.updateNid(nid, nidDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{nid}")
    public ResponseEntity<Void> deleteNid(@PathVariable Long nid) {
        boolean deleted = nidService.deleteNid(nid);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<NidDTO> getNidByUserId(@PathVariable Long userId) {
        NidDTO found = nidService.getByUserId(userId);
        return ResponseEntity.ok(found);
    }

}
