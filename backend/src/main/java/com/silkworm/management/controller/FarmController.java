package com.silkworm.management.controller;

import com.silkworm.management.model.Alert;
import com.silkworm.management.model.FeedingRecord;
import com.silkworm.management.model.MulberryField;
import com.silkworm.management.model.SilkwormBatch;
import com.silkworm.management.service.FarmService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class FarmController {

    private final FarmService farmService;

    public FarmController(FarmService farmService) {
        this.farmService = farmService;
    }

    @GetMapping("/fields")
    public List<MulberryField> listFields() {
        return farmService.listFields();
    }

    @PostMapping("/fields")
    public MulberryField addField(@RequestBody @Valid MulberryField field) {
        return farmService.addField(field);
    }

    @GetMapping("/batches")
    public List<SilkwormBatch> listBatches() {
        return farmService.listBatches();
    }

    @PostMapping("/batches")
    public SilkwormBatch addBatch(@RequestBody @Valid SilkwormBatch batch) {
        return farmService.addBatch(batch);
    }

    @GetMapping("/feedings")
    public List<FeedingRecord> listFeedings() {
        return farmService.listFeedings();
    }

    @PostMapping("/feedings")
    public FeedingRecord addFeeding(@RequestBody @Valid FeedingRecord feeding) {
        return farmService.addFeeding(feeding);
    }

    @GetMapping("/stats")
    public Map<String, Object> stats() {
        return farmService.statistics();
    }

    @GetMapping("/alerts")
    public List<Alert> listAlerts() {
        return farmService.getAlerts();
    }
}
