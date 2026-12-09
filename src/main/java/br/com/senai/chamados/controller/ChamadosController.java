package br.com.senai.chamados.controller;

import java.util.List;

import br.com.senai.chamados.dto.ChamadosRequest;
import br.com.senai.chamados.dto.ChamadosResponse;
import br.com.senai.chamados.repository.ChamadosRepository;
import br.com.senai.chamados.service.ChamadosService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadosController {

    private final ChamadosService chamadosService;

    public ChamadosController(ChamadosService chamadosService) {
        this.chamadosService = chamadosService;
    }

    @PostMapping
    public ResponseEntity<ChamadosResponse> create(@RequestBody ChamadosRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(chamadosService.criar(request));
    }

    @GetMapping
    public List<ChamadosResponse> read() {
        return chamadosService.read();
    }

    @PutMapping
    public ChamadosResponse update(@RequestBody ChamadosRequest request) {
        return chamadosService.update(request);
    }

    @DeleteMapping
    public ChamadosResponse delete(@RequestBody ChamadosRequest request) {
        return chamadosService.delete(request);
    }
}
