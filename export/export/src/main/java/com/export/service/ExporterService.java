package com.export.service;


import com.export.data.ExporterDate;
import com.export.data.ExporterRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExporterService
{

    @Autowired
    private ExporterRespository exporterRespository;

    public ExporterDate createExporterDate(ExporterDate exp1) {
        return exporterRespository.save(exp1);
    }

    public ExporterDate updateExporterDate(ExporterDate exp3) {
        return exporterRespository.save(exp3);
    }

    public ExporterDate deleteExporterDate(int id) {
        Optional<ExporterDate> exp = exporterRespository.findById(id);
        if (exp.isPresent()) {
            exporterRespository.deleteById(id);
            return exp.get();
        }
        return null;
    }

    public List<ExporterDate> getAllExporterDate() {
        return exporterRespository.findAll();
    }

    public ExporterDate getExporterDateById(int id) {
        Optional<ExporterDate> exp = exporterRespository.findById(id);
        return exp.orElse(null);
    }
}
