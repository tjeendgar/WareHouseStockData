package com.honeywell.l1problem.controller;

import com.honeywell.l1problem.entity.WarehouseStockData;
import com.honeywell.l1problem.service.WarehouseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5175")
@RestController
@RequestMapping("/api")
public class WarehouseController {
    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseStockData warehouseStockData,WarehouseService warehouseService){

        this.warehouseService = warehouseService;
    }

    @GetMapping("/movements")
    public List<WarehouseStockData> getAllMovements(@RequestParam String from,@RequestParam String to, @RequestParam(required = false) String type, @RequestParam(defaultValue = "0") int page,                                                    @RequestParam(defaultValue = "10") int size ){
        return warehouseService.getSequentialData(from,to,type,page,size);
    }

}
