package br.com.unifecaf.sistemaautomotivo.service;

import br.com.unifecaf.sistemaautomotivo.dto.ModeloRequestDTO;
import br.com.unifecaf.sistemaautomotivo.exception.RecursoNaoEncontradoException;
import br.com.unifecaf.sistemaautomotivo.model.Marca;
import br.com.unifecaf.sistemaautomotivo.model.Modelo;
import br.com.unifecaf.sistemaautomotivo.repository.ModeloRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ModeloService {

    private final ModeloRepository repository;
    private final MarcaService marcaService;

    public ModeloService(ModeloRepository repository, MarcaService marcaService) {
        this.repository = repository;
        this.marcaService = marcaService;
    }

    public List<Modelo> listar(Long marcaId) {
        if (marcaId == null) {
            return repository.findAll();
        }
        return repository.findByMarcaId(marcaId);
    }

    public Modelo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Modelo não encontrado."));
    }

    public Modelo cadastrar(ModeloRequestDTO dto) {
        Marca marca = marcaService.buscarPorId(dto.getMarcaId());
        Modelo modelo = new Modelo(dto.getNome().trim(), marca);
        return repository.save(modelo);
    }

    public Modelo atualizar(Long id, ModeloRequestDTO dto) {
        Modelo modelo = buscarPorId(id);
        Marca marca = marcaService.buscarPorId(dto.getMarcaId());
        modelo.setNome(dto.getNome().trim());
        modelo.setMarca(marca);
        return repository.save(modelo);
    }

    public void remover(Long id) {
        Modelo modelo = buscarPorId(id);
        repository.delete(modelo);
    }
}
