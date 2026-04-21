package com.silkworm.management.service;

import com.silkworm.management.model.Alert;
import com.silkworm.management.model.FeedingRecord;
import com.silkworm.management.model.MulberryField;
import com.silkworm.management.model.SilkwormBatch;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.HashMap;
import java.util.stream.Collectors;

@Service
public class FarmService {

    private final List<MulberryField> fields = new ArrayList<>();
    private final List<SilkwormBatch> batches = new ArrayList<>();
    private final List<FeedingRecord> feedings = new ArrayList<>();

    private final AtomicLong fieldId = new AtomicLong(1);
    private final AtomicLong batchId = new AtomicLong(1);
    private final AtomicLong feedingId = new AtomicLong(1);

    private static final Map<String, Double> LEAF_CONSUMPTION_PER_1000 = new HashMap<>();
    private static final Map<String, String> STAGE_NORMALIZATION = new HashMap<>();
    
    static {
        LEAF_CONSUMPTION_PER_1000.put("一龄", 0.1);
        LEAF_CONSUMPTION_PER_1000.put("二龄", 0.3);
        LEAF_CONSUMPTION_PER_1000.put("三龄", 1.0);
        LEAF_CONSUMPTION_PER_1000.put("四龄", 3.0);
        LEAF_CONSUMPTION_PER_1000.put("五龄", 10.0);

        STAGE_NORMALIZATION.put("1龄", "一龄");
        STAGE_NORMALIZATION.put("2龄", "二龄");
        STAGE_NORMALIZATION.put("3龄", "三龄");
        STAGE_NORMALIZATION.put("4龄", "四龄");
        STAGE_NORMALIZATION.put("5龄", "五龄");
        STAGE_NORMALIZATION.put("1", "一龄");
        STAGE_NORMALIZATION.put("2", "二龄");
        STAGE_NORMALIZATION.put("3", "三龄");
        STAGE_NORMALIZATION.put("4", "四龄");
        STAGE_NORMALIZATION.put("5", "五龄");
    }

    private static final double DEVIATION_THRESHOLD = 0.3;

    private String normalizeStage(String stage) {
        if (stage == null) return "一龄";
        String trimmed = stage.trim();
        return STAGE_NORMALIZATION.getOrDefault(trimmed, trimmed);
    }

    @PostConstruct
    public void initDemoData() {
        fields.add(new MulberryField(fieldId.getAndIncrement(), "一号桑园", "东区", 12.5));
        fields.add(new MulberryField(fieldId.getAndIncrement(), "二号桑园", "西区", 8.0));

        batches.add(new SilkwormBatch(batchId.getAndIncrement(), "蚕室A", "三龄", 5200));
        batches.add(new SilkwormBatch(batchId.getAndIncrement(), "蚕室B", "四龄", 4300));

        feedings.add(new FeedingRecord(feedingId.getAndIncrement(), 1L, "2026-04-20", 115.0));
        feedings.add(new FeedingRecord(feedingId.getAndIncrement(), 2L, "2026-04-20", 97.5));
    }

    public List<MulberryField> listFields() { return fields; }
    public List<SilkwormBatch> listBatches() { return batches; }
    public List<FeedingRecord> listFeedings() { return feedings; }

    public MulberryField addField(MulberryField field) {
        field.setId(fieldId.getAndIncrement());
        fields.add(field);
        return field;
    }

    public SilkwormBatch addBatch(SilkwormBatch batch) {
        batch.setId(batchId.getAndIncrement());
        batches.add(batch);
        return batch;
    }

    public FeedingRecord addFeeding(FeedingRecord feeding) {
        feeding.setId(feedingId.getAndIncrement());
        feedings.add(feeding);
        return feeding;
    }

    public Map<String, Object> statistics() {
        double totalFieldArea = fields.stream().mapToDouble(MulberryField::getArea).sum();
        int totalSilkwormCount = batches.stream().mapToInt(SilkwormBatch::getCount).sum();
        double totalLeafWeight = feedings.stream().mapToDouble(FeedingRecord::getLeafWeight).sum();

        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("fieldCount", fields.size());
        stats.put("totalFieldArea", totalFieldArea);
        stats.put("batchCount", batches.size());
        stats.put("totalSilkwormCount", totalSilkwormCount);
        stats.put("feedingCount", feedings.size());
        stats.put("totalLeafWeight", totalLeafWeight);
        return stats;
    }

    public List<Alert> getAlerts() {
        List<Alert> alerts = new ArrayList<>();
        long alertId = 1;

        Map<Long, Double> batchTotalFeeding = feedings.stream()
                .collect(Collectors.groupingBy(
                        FeedingRecord::getBatchId,
                        Collectors.summingDouble(FeedingRecord::getLeafWeight)
                ));

        for (SilkwormBatch batch : batches) {
            String normalizedStage = normalizeStage(batch.getStage());
            double consumptionPer1000 = LEAF_CONSUMPTION_PER_1000.getOrDefault(normalizedStage, 1.0);
            double estimatedDaily = (batch.getCount() / 1000.0) * consumptionPer1000;
            double estimatedWeekly = estimatedDaily * 7;

            Double actualTotal = batchTotalFeeding.getOrDefault(batch.getId(), 0.0);

            if (actualTotal > 0) {
                double deviation = Math.abs(actualTotal - estimatedWeekly) / estimatedWeekly;
                if (deviation > DEVIATION_THRESHOLD) {
                    String type = "喂养预警";
                    String level = deviation > 0.5 ? "严重" : "警告";
                    String message = actualTotal < estimatedWeekly ? "喂养不足" : "喂养过量";
                    String detail = String.format(
                            "批次%d（%s）：估算每周应喂%.1fkg，实际已喂%.1fkg，偏差%.0f%%",
                            batch.getId(), normalizedStage, estimatedWeekly, actualTotal, deviation * 100
                    );
                    alerts.add(new Alert(
                            alertId++, type, level, message,
                            batch.getId(), batch.getRoomName() + " - " + normalizedStage, detail
                    ));
                }
            }

            if ("五龄".equals(normalizedStage)) {
                alerts.add(new Alert(
                        alertId++, "结茧预警", "警告", "即将结茧",
                        batch.getId(), batch.getRoomName() + " - " + normalizedStage,
                        String.format("批次%d（%s）已进入五龄期，即将结茧，请提前做好准备",
                                batch.getId(), batch.getRoomName())
                ));
            }
        }

        return alerts;
    }
}
