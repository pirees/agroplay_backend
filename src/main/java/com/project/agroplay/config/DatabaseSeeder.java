package com.project.agroplay.config;

import com.project.agroplay.entity.Laboratorio;
import com.project.agroplay.entity.Produtor;
import com.project.agroplay.entity.Propriedade;
import com.project.agroplay.repository.LaboratorioRepository;
import com.project.agroplay.repository.ProdutorRepository;
import com.project.agroplay.repository.PropriedadeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DatabaseSeeder {

    private final LaboratorioRepository laboratorioRepository;
    private final PropriedadeRepository propriedadeRepository;
    private final ProdutorRepository produtorRepository;

    private static final int EXPECTED_LABS      = 4;
    private static final int EXPECTED_PROPS     = 6;
    private static final int EXPECTED_PRODUTORES = 8;

    @Bean
    CommandLineRunner initDatabase() {
        return args -> {
            boolean needsSeed = laboratorioRepository.count() < EXPECTED_LABS
                    || propriedadeRepository.count() < EXPECTED_PROPS
                    || produtorRepository.count() < EXPECTED_PRODUTORES;

            if (!needsSeed) return;

            produtorRepository.deleteAll();
            propriedadeRepository.deleteAll();
            laboratorioRepository.deleteAll();

            Laboratorio lab1 = lab("Laboratório Análises Agro", "11.222.333/0001-44", "Av. Central, 100 - Curitiba/PR");
            Laboratorio lab2 = lab("Laboratório Solo e Clima",  "22.333.444/0001-55", "Rua das Flores, 200 - Londrina/PR");
            Laboratorio lab3 = lab("Laboratório BioTerra",      "33.444.555/0001-66", "Estrada do Campo, 350 - Maringá/PR");
            Laboratorio lab4 = lab("Laboratório Folha Verde",   "44.555.666/0001-77", "Rodovia PR-445, Km 12 - Cascavel/PR");
            laboratorioRepository.saveAll(List.of(lab1, lab2, lab3, lab4));

            Propriedade prop1 = prop("Fazenda Sol Nascente", "123.456.789-00", "Rodovia BR-101, Km 45 - Paranaguá/PR",  new BigDecimal("320.50"));
            Propriedade prop2 = prop("Fazenda Boa Vista",    "987.654.321-00", "Estrada Rural, Km 10 - Ponta Grossa/PR", new BigDecimal("180.00"));
            Propriedade prop3 = prop("Sítio Água Limpa",     "111.222.333-44", "Linha Colonial, s/n - Francisco Beltrão/PR", new BigDecimal("95.75"));
            Propriedade prop4 = prop("Haras Campo Aberto",   "555.666.777-88", "Rodovia PR-317, Km 8 - Umuarama/PR",    new BigDecimal("450.00"));
            Propriedade prop5 = prop("Granja Raio de Sol",   "222.333.444-55", "Av. Agrícola, 780 - Toledo/PR",          new BigDecimal("60.25"));
            Propriedade prop6 = prop("Chácara Primavera",    "333.444.555-66", "Estrada das Colinas, Km 3 - Apucarana/PR", new BigDecimal("28.00"));
            propriedadeRepository.saveAll(List.of(prop1, prop2, prop3, prop4, prop5, prop6));

            Produtor p1 = produtor(
                    "Manoel da Silva Ribeiro", "111.222.333-44", "Rua das Araucárias, 10 - Curitiba/PR",
                    "2026-01-10T08:00:00Z", "2026-06-30T18:00:00Z",
                    "Produtor com foco em soja e milho. Iniciando integração com o sistema.",
                    new BigDecimal("120000.00"), lab1, List.of(prop1, prop2));

            Produtor p2 = produtor(
                    "Joana Ferreira Campos", "222.333.444-55", "Alameda Rural, 55 - Londrina/PR",
                    "2026-02-01T08:00:00Z", "2026-08-31T18:00:00Z",
                    "Especialista em cultivo orgânico de hortaliças.",
                    new BigDecimal("85000.00"), lab1, List.of(prop3));

            Produtor p3 = produtor(
                    "Carlos Eduardo Teixeira", "333.444.555-66", "Estrada Velha, Km 7 - Ponta Grossa/PR",
                    "2026-03-15T08:00:00Z", "2026-09-15T18:00:00Z",
                    "Produtor de café e trigo. Aguardando análise de solo.",
                    new BigDecimal("200000.00"), lab1, List.of(prop1, prop4));

            Produtor p4 = produtor(
                    "Ana Paula Rodrigues", "444.555.666-77", "Av. das Palmeiras, 200 - Maringá/PR",
                    "2026-01-20T08:00:00Z", "2026-07-20T18:00:00Z",
                    "Produção de cana-de-açúcar. Em fase de expansão da propriedade.",
                    new BigDecimal("310000.00"), lab2, List.of(prop4, prop5));

            Produtor p5 = produtor(
                    "Roberto Alves Mendonça", "555.666.777-88", "Rodovia PR-323, Km 20 - Umuarama/PR",
                    "2026-04-01T08:00:00Z", "2026-10-01T18:00:00Z",
                    "Pecuarista com integração lavoura-pecuária.",
                    new BigDecimal("175000.00"), lab2, List.of(prop2, prop6));

            Produtor p6 = produtor(
                    "Fernanda Lima Souza", "666.777.888-99", "Chácara das Rosas, s/n - Apucarana/PR",
                    "2026-05-01T08:00:00Z", "2026-11-30T18:00:00Z",
                    "Produção de flores ornamentais para exportação.",
                    new BigDecimal("55000.00"), lab3, List.of(prop6));

            Produtor p7 = produtor(
                    "Marcelo Henrique Barros", "777.888.999-00", "Linha Progresso, 300 - Toledo/PR",
                    "2026-06-01T08:00:00Z", "2026-12-31T18:00:00Z",
                    "Avicultor. Cadastro revisado em junho/2026.",
                    new BigDecimal("430000.00"), lab3, List.of(prop3, prop5));

            Produtor p8 = produtor(
                    "Lucia Aparecida Nunes", "888.999.000-11", "Rua do Pinheiro, 45 - Cascavel/PR",
                    "2026-03-01T08:00:00Z", "2026-09-01T18:00:00Z",
                    "Fruticultura de clima temperado. Primeira safra em andamento.",
                    new BigDecimal("68000.00"), lab4, List.of(prop1, prop3));

            produtorRepository.saveAll(List.of(p1, p2, p3, p4, p5, p6, p7, p8));
        };
    }

    private Laboratorio lab(String nome, String inscricaoFiscal, String endereco) {
        Laboratorio l = new Laboratorio();
        l.setNome(nome);
        l.setInscricaoFiscal(inscricaoFiscal);
        l.setEndereco(endereco);
        return l;
    }

    private Propriedade prop(String nome, String inscricaoFiscal, String endereco, BigDecimal areaHectares) {
        Propriedade p = new Propriedade();
        p.setNome(nome);
        p.setInscricaoFiscal(inscricaoFiscal);
        p.setEndereco(endereco);
        p.setAreaHectares(areaHectares);
        return p;
    }

    private Produtor produtor(String nome, String inscricaoFiscal, String endereco,
                               String dataInicial, String dataFinal, String observacoes,
                               BigDecimal faturamento, Laboratorio laboratorio, List<Propriedade> propriedades) {
        Produtor p = new Produtor();
        p.setNome(nome);
        p.setInscricaoFiscal(inscricaoFiscal);
        p.setEndereco(endereco);
        p.setDataInicial(Instant.parse(dataInicial));
        p.setDataFinal(Instant.parse(dataFinal));
        p.setObservacoes(observacoes);
        p.setFaturamentoProducao(faturamento);
        p.setLaboratorio(laboratorio);
        p.setPropriedades(propriedades);
        return p;
    }
}
