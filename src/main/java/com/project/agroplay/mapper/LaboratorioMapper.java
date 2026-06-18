package com.project.agroplay.mapper;

import com.project.agroplay.entity.Laboratorio;
import com.project.agroplay.record.LaboratorioResponseRecord;
import org.springframework.stereotype.Component;

@Component
public class LaboratorioMapper {

    public LaboratorioResponseRecord toResponse(Laboratorio laboratorio) {
        return new LaboratorioResponseRecord(
                laboratorio.getId(),
                laboratorio.getNome(),
                laboratorio.getInscricaoFiscal(),
                laboratorio.getEndereco()
        );
    }
}
