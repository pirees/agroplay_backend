package com.project.agroplay.mapper;

import com.project.agroplay.entity.Produtor;
import com.project.agroplay.record.ProdutorResponseRecord;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProdutorMapper {

    private final LaboratorioMapper laboratorioMapper;
    private final PropriedadeMapper propriedadeMapper;

    public ProdutorResponseRecord toResponse(Produtor produtor) {
        return new ProdutorResponseRecord(
                produtor.getId(),
                produtor.getNome(),
                produtor.getDataInicial(),
                produtor.getDataFinal(),
                produtor.getPropriedades()
                        .stream()
                        .map(propriedadeMapper::toResponse)
                        .toList(),
                laboratorioMapper.toResponse(produtor.getLaboratorio()),
                produtor.getObservacoes()
        );
    }
}
