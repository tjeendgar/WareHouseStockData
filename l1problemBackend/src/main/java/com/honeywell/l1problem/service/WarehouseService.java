package com.honeywell.l1problem.service;

import com.honeywell.l1problem.entity.WarehouseStockData;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WarehouseService {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private List<WarehouseStockData> cachedData = new ArrayList<>();

    // 1. LOAD DATA: Reads directly from your file in resources
    public List<WarehouseStockData> loadData() {
        try (InputStream data = TypeReference.class.getResourceAsStream("/mock_movements.json")) {
            if (data == null) {
                System.out.println("File not found in resources!");
                return new ArrayList<>();
            }
            this.cachedData = objectMapper.readValue(data, new TypeReference<List<WarehouseStockData>>() {});
            return cachedData;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    public List<WarehouseStockData> getAllData() {
        if (cachedData.isEmpty()) {
            return loadData();
        }
        return cachedData;
    }
    public List<WarehouseStockData> getSequentialData(String from, String to, String type, int page, int size) {
        LocalDate startDate = LocalDate.parse(from);
        LocalDate endDate = LocalDate.parse(to);

        List<WarehouseStockData> filteredList = getAllData().stream()
                .filter(m -> {
                    // Parse "2026-02-11T19:58:24Z" to LocalDate
                    LocalDate mDate = ZonedDateTime.parse(m.getTimestamp()).toLocalDate();
                    return (mDate.isEqual(startDate) || mDate.isAfter(startDate)) &&
                            (mDate.isEqual(endDate) || mDate.isBefore(endDate));
                })
                .filter(m -> type == null || m.getMovementType().equalsIgnoreCase(type))
                .collect(Collectors.toList());

        // Apply Pagination
        int fromIndex = page * size;
        if (fromIndex >= filteredList.size()) return new ArrayList<>();
        int toIndex = Math.min(fromIndex + size, filteredList.size());

        return filteredList.subList(fromIndex, toIndex);
    }

}
