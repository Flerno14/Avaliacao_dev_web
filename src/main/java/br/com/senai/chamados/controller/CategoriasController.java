package br.com.senai.chamados.controller;

import br.com.senai.chamados.dto.CategoriaRequest;
import br.com.senai.chamados.dto.CategoriaResponse;
import br.com.senai.chamados.repository.CategoriaRepository;
import br.com.senai.chamados.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriasService;

    public CategoriaController(CategoriaService categoriasService) {
        this.categoriasService = categoriasService;
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse> create(@RequestBody CategoriaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriasService.criar(request));
    }

    @GetMapping
    public List<CategoriaResponse> read() {
        return categoriasService.read();
    }

    @PutMapping
    public CategoriaResponse update(@RequestBody CategoriaRequest request) {
        return categoriasService.update(request);
    }

    @DeleteMapping
    public CategoriaResponse delete(@RequestBody CategoriaRequest request) {
        return categoriasService.delete(request);
    }
}
