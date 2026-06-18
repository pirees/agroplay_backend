package com.project.agroplay.service;

import com.project.agroplay.entity.Laboratorio;
import com.project.agroplay.entity.Produtor;
import com.project.agroplay.entity.Propriedade;
import com.project.agroplay.exception.EntidadeNaoEncontradaException;
import com.project.agroplay.mapper.ProdutorMapper;
import com.project.agroplay.record.ProdutorRequestRecord;
import com.project.agroplay.record.ProdutorResponseRecord;
import com.project.agroplay.repository.LaboratorioRepository;
import com.project.agroplay.repository.ProdutorRepository;
import com.project.agroplay.repository.PropriedadeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutorService {

    private static final String PRODUTOR_NAO_ENCONTRADO = "Produtor não encontrado com id: ";

    private final ProdutorRepository produtorRepository;
    private final PropriedadeRepository propriedadeRepository;
    private final LaboratorioRepository laboratorioRepository;
    private final ProdutorMapper produtorMapper;

    @Transactional(readOnly = true)
    public List<ProdutorResponseRecord> listarTodosProdutores() {
        return produtorRepository.findAll()
                .stream()
                .map(produtorMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProdutorResponseRecord buscarPorId(Long id) {
        Produtor produtor = produtorRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(PRODUTOR_NAO_ENCONTRADO + id));
        return produtorMapper.toResponse(produtor);
    }

    @Transactional
    public ProdutorResponseRecord criarProdutor(ProdutorRequestRecord request) {
        Laboratorio laboratorio = laboratorioRepository.findById(request.laboratorioId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Laboratório não encontrado com id: " + request.laboratorioId()));

        List<Propriedade> propriedades = resolverPropriedades(request.propriedadeIds());

        Produtor produtor = new Produtor();
        aplicarDados(produtor, request, laboratorio, propriedades);

        return produtorMapper.toResponse(produtorRepository.save(produtor));
    }

    @Transactional
    public ProdutorResponseRecord atualizarProdutor(Long id, ProdutorRequestRecord request) {
        Produtor produtor = produtorRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(PRODUTOR_NAO_ENCONTRADO + id));

        Laboratorio laboratorio = laboratorioRepository.findById(request.laboratorioId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Laboratório não encontrado com id: " + request.laboratorioId()));

        List<Propriedade> propriedades = resolverPropriedades(request.propriedadeIds());

        aplicarDados(produtor, request, laboratorio, propriedades);

        return produtorMapper.toResponse(produtorRepository.save(produtor));
    }

    @Transactional
    public void deletarProdutor(Long id) {
        Produtor produtor = produtorRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException(PRODUTOR_NAO_ENCONTRADO + id));
        produtorRepository.delete(produtor);
    }

    private List<Propriedade> resolverPropriedades(List<Long> ids) {
        List<Propriedade> encontradas = propriedadeRepository.findAllById(ids);
        if (encontradas.size() != ids.size()) {
            List<Long> encontradasIds = encontradas.stream().map(Propriedade::getId).toList();
            List<Long> naoEncontradas = ids.stream().filter(id -> !encontradasIds.contains(id)).toList();
            throw new EntidadeNaoEncontradaException("Propriedades não encontradas com ids: " + naoEncontradas);
        }
        return encontradas;
    }

    private void aplicarDados(Produtor produtor, ProdutorRequestRecord request,
                               Laboratorio laboratorio, List<Propriedade> propriedades) {
        produtor.setNome(request.nome());
        produtor.setInscricaoFiscal(request.inscricaoFiscal());
        produtor.setEndereco(request.endereco());
        produtor.setDataInicial(request.dataInicial());
        produtor.setDataFinal(request.dataFinal());
        produtor.setObservacoes(request.observacoes());
        produtor.setFaturamentoProducao(request.faturamentoProducao());
        produtor.setLaboratorio(laboratorio);
        produtor.setPropriedades(propriedades);
    }
}
