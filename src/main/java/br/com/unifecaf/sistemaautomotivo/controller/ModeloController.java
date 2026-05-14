package br.com.unifecaf.sistemaautomotivo.controller;

import br.com.unifecaf.sistemaautomotivo.dto.ModeloRequestDTO;
import br.com.unifecaf.sistemaautomotivo.model.Modelo;
import br.com.unifecaf.sistemaautomotivo.service.ModeloService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/modelos")
@CrossOrigin(origins = "*")
public class ModeloController {

    private final ModeloService service;

    public ModeloController(ModeloService service) {
        this.service = service;
    }

    @GetMapping
    public List<Modelo> listar(@RequestParam(required = false) Long marcaId) {
        return service.listar(marcaId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Modelo cadastrar(@Valid @RequestBody ModeloRequestDTO dto) {
        return service.cadastrar(dto);
    }

    @PutMapping("/{id}")
    public Modelo atualizar(@PathVariable Long id, @Valid @RequestBody ModeloRequestDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }
}
