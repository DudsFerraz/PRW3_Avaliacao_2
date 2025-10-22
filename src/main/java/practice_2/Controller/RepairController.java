package practice_2.Controller;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import practice_2.DTO.AlterRepairDTO;
import practice_2.DTO.RepairCreationDTO;
import practice_2.DTO.RepairFullDTO;
import practice_2.DTO.RepairResponseDTO;
import practice_2.Domain.Repair;
import practice_2.Repository.IRepairRepository;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/repair")
public class RepairController {

    private final IRepairRepository repairRepo;

    public RepairController(IRepairRepository repairRepo) {
        this.repairRepo = repairRepo;
    }


    @PostMapping()
    @Transactional
    public ResponseEntity<RepairResponseDTO> createRepair(@RequestBody @Valid RepairCreationDTO dto) {
        Repair newRepair = new Repair(dto);
        repairRepo.save(newRepair);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                            .path("/{id}")
                            .buildAndExpand(newRepair)
                            .toUri();

        return ResponseEntity.created(location).body(newRepair.toResponseDTO());
    }

    @GetMapping()
    public ResponseEntity<Page<RepairResponseDTO>> getRepairs(Pageable pageable) {

        return ResponseEntity.ok(
                repairRepo.findAllByActiveTrue(pageable)
                        .map(Repair::toResponseDTO)
        );
    }

    @GetMapping("/full")
    public ResponseEntity<Page<RepairFullDTO>> getFullRepairs(Pageable pageable) {

        return ResponseEntity.ok(
                repairRepo.findAllByActiveTrue(pageable)
                        .map(Repair::toFullDTO)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<RepairResponseDTO> getRepairById(@PathVariable Long id) {

        return repairRepo.findByIdAndActiveTrue(id)
                .map(Repair::toResponseDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/full/{id}")
    public ResponseEntity<RepairFullDTO> getFullRepairById(@PathVariable Long id) {

        return repairRepo.findByIdAndActiveTrue(id)
                .map(Repair::toFullDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity deactivateRepair(@PathVariable Long id) {

        return repairRepo.findByIdAndActiveTrue(id)
                .map(repair -> {
                    repair.deactivate();
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/alterRepair/{id}")
    @Transactional
    public ResponseEntity<AlterRepairDTO> alterRepair(@PathVariable Long id, @RequestBody @Valid AlterRepairDTO dto) {

        return repairRepo.findByIdAndActiveTrue(id)
                .map(repair -> {
                    repair.alterRepair(dto);
                    return ResponseEntity.ok(dto);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
