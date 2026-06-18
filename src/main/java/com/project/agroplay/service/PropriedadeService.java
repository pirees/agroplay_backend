package com.project.agroplay.service;

import com.project.agroplay.entity.Propriedade;
import com.project.agroplay.mapper.PropriedadeMapper;
import com.project.agroplay.record.PropriedadeResponseRecord;
import com.project.agroplay.repository.PropriedadeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PropriedadeService {

    private final PropriedadeRepository propriedadeRepository;
    private final PropriedadeMapper propriedadeMapper;

    @Transactional(readOnly = true)
    public List<PropriedadeResponseRecord> listarTodasPropriedades() {
        return propriedadeRepository.findAll()
                .stream()
                .map(propriedadeMapper::toResponse)
                .toList();
    }

}
