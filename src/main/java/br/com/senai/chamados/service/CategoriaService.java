package br.com.senai.chamados.service;

import br.com.senai.chamados.domain.Categoria;
import br.com.senai.chamados.dto.CategoriaRequest;
import br.com.senai.chamados.dto.CategoriaResponse;
import br.com.senai.chamados.repository.CategoriaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {
    private final CategoriaRepository repository;
    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }
    
    public CategoriaResponse criar(CategoriaRequest request) {
        Categoria Categoria = new Categoria();
        Categoria.setNome(request.nome());
        Categoria.setDescricao(request.descricao());
        return resposta(repository.save(Categoria));
    }

    public List<CategoriaResponse> listar() {
        return repository.findAll().stream().map(this::resposta).toList();
    }

    public CategoriaResponse resposta(Categoria Categoria) {
        return new CategoriaResponse(
                Categoria.getId(),
                Categoria.getNome(),
                Categoria.getDescricao());
    }
}
