package br.com.unifecaf.sistemaautomotivo.controller;

import br.com.unifecaf.sistemaautomotivo.dto.VeiculoRequestDTO;
import br.com.unifecaf.sistemaautomotivo.dto.VeiculoResponseDTO;
import br.com.unifecaf.sistemaautomotivo.model.StatusVeiculo;
import br.com.unifecaf.sistemaautomotivo.service.VeiculoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
@CrossOrigin(origins = "*")
public class VeiculoController {

    private final VeiculoService service;

    public VeiculoController(VeiculoService service) {
        this.service = service;
    }

    @GetMapping
    public List<VeiculoResponseDTO> listarComFiltros(
            @RequestParam(required = false) Long marcaId,
            @RequestParam(required = false) Long modeloId,
            @RequestParam(required = false) Integer anoMinimo,
            @RequestParam(required = false) Integer anoMaximo,
            @RequestParam(required = false) BigDecimal precoMaximo,
            @RequestParam(required = false) StatusVeiculo status) {
        return service.listarComFiltros(marcaId, modeloId, anoMinimo, anoMaximo, precoMaximo, status);
    }

    @GetMapping("/{id}")
    public VeiculoResponseDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VeiculoResponseDTO cadastrar(@Valid @RequestBody VeiculoRequestDTO dto) {
        return service.cadastrar(dto);
    }

    @PutMapping("/{id}")
    public VeiculoResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody VeiculoRequestDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }
}
