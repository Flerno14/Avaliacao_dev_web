package br.com.senai.chamados.service;

import br.com.senai.chamados.domain.Chamados;
import br.com.senai.chamados.dto.ChamadosRequest;
import br.com.senai.chamados.dto.ChamadosResponse;
import br.com.senai.chamados.repository.CategoriaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ChamadosService {
    private final ChamadosRepository repository;
    public ChamadosService(ChamadosRepository repository) {
        this.repository = repository;
    }

    public ChamadosResponse criar(ChamadosRequest request) {
        Chamados Chamados = new Categoria();
        Chamados.setNome(request.nome());
        Chamados.setDescricao(request.descricao());
        return resposta(repository.save(Chamados));
    }

    public List<ChamadosResponse> listar() {
        return repository.findAll().stream().map(this::resposta).toList();
    }

    public ChamadosResponse resposta(Chamados Chamados) {
        return new ChamadosResponse(
                Chamados.getId(),
                Chamados.getNome(),
                Chamados.getDescricao());
    }
}
