package br.com.unifecaf.sistemaautomotivo.service;

import br.com.unifecaf.sistemaautomotivo.dto.VeiculoRequestDTO;
import br.com.unifecaf.sistemaautomotivo.dto.VeiculoResponseDTO;
import br.com.unifecaf.sistemaautomotivo.exception.RecursoNaoEncontradoException;
import br.com.unifecaf.sistemaautomotivo.model.Modelo;
import br.com.unifecaf.sistemaautomotivo.model.StatusVeiculo;
import br.com.unifecaf.sistemaautomotivo.model.Veiculo;
import br.com.unifecaf.sistemaautomotivo.repository.VeiculoRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository repository;
    private final ModeloService modeloService;

    public VeiculoService(VeiculoRepository repository, ModeloService modeloService) {
        this.repository = repository;
        this.modeloService = modeloService;
    }

    public List<VeiculoResponseDTO> listarComFiltros(Long marcaId, Long modeloId,
                                                      Integer anoMinimo, Integer anoMaximo,
                                                      BigDecimal precoMaximo, StatusVeiculo status) {
        return repository.filtrar(marcaId, modeloId, anoMinimo, anoMaximo, precoMaximo, status)
                .stream()
                .map(VeiculoResponseDTO::new)
                .toList();
    }

    public VeiculoResponseDTO buscarPorId(Long id) {
        return new VeiculoResponseDTO(buscarEntidadePorId(id));
    }

    private Veiculo buscarEntidadePorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Veículo não encontrado."));
    }

    public VeiculoResponseDTO cadastrar(VeiculoRequestDTO dto) {
        Modelo modelo = modeloService.buscarPorId(dto.getModeloId());
        Veiculo veiculo = new Veiculo();
        preencherDados(veiculo, dto, modelo);
        return new VeiculoResponseDTO(repository.save(veiculo));
    }

    public VeiculoResponseDTO atualizar(Long id, VeiculoRequestDTO dto) {
        Veiculo veiculo = buscarEntidadePorId(id);
        Modelo modelo = modeloService.buscarPorId(dto.getModeloId());
        preencherDados(veiculo, dto, modelo);
        return new VeiculoResponseDTO(repository.save(veiculo));
    }

    public void remover(Long id) {
        Veiculo veiculo = buscarEntidadePorId(id);
        repository.delete(veiculo);
    }

    private void preencherDados(Veiculo veiculo, VeiculoRequestDTO dto, Modelo modelo) {
        veiculo.setModelo(modelo);
        veiculo.setAnoFabricacao(dto.getAnoFabricacao());
        veiculo.setCor(dto.getCor().trim());
        veiculo.setPreco(dto.getPreco());
        veiculo.setQuilometragem(dto.getQuilometragem());
        veiculo.setStatus(dto.getStatus());
        veiculo.setTipo(dto.getTipo());
    }
}
