package com.project.agroplay.mapper;

import com.project.agroplay.entity.Propriedade;
import com.project.agroplay.record.PropriedadeResponseRecord;
import org.springframework.stereotype.Component;

@Component
public class PropriedadeMapper {

    public PropriedadeResponseRecord toResponse(Propriedade propriedade) {
        return new PropriedadeResponseRecord(
                propriedade.getId(),
                propriedade.getNome(),
                propriedade.getInscricaoFiscal(),
                propriedade.getEndereco()
        );
    }
}
