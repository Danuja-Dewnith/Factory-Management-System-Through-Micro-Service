package com.export.controller;

import com.export.data.ExporterDate;
import com.export.service.ExporterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class ExporterController
{
    @Autowired
    private ExporterService exporterService;

    @GetMapping(path = "/exporters")
    public List<ExporterDate> getAllExporters() {
        return exporterService.getAllExporterDate();
    }

    @GetMapping(path = "/exporters/{id}")
    public ExporterDate getById(@PathVariable int id) {
        return exporterService.getExporterDateById(id);
    }

    @PostMapping(path = "/exporters")
    public ExporterDate createExporterDate(@RequestBody ExporterDate exp1) {
        return exporterService.createExporterDate(exp1);
    }

    @PutMapping(path = "/exporters")
    public ExporterDate updateExporterDate(@RequestBody ExporterDate exp3) {
        return exporterService.updateExporterDate(exp3);
    }

    @DeleteMapping(path = "/exporters/{id}")
    public ExporterDate deleteExporterDate(@PathVariable int id) {
        return exporterService.deleteExporterDate(id);
    }
}
