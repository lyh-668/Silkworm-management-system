package com.silkworm.management.service;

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

@Service
public class FarmService {

    private final List<MulberryField> fields = new ArrayList<>();
    private final List<SilkwormBatch> batches = new ArrayList<>();
    private final List<FeedingRecord> feedings = new ArrayList<>();

    private final AtomicLong fieldId = new AtomicLong(1);
    private final AtomicLong batchId = new AtomicLong(1);
    private final AtomicLong feedingId = new AtomicLong(1);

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
}
