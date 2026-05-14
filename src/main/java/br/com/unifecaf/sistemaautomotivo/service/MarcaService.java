package br.com.unifecaf.sistemaautomotivo.service;

import br.com.unifecaf.sistemaautomotivo.dto.MarcaDTO;
import br.com.unifecaf.sistemaautomotivo.exception.RecursoNaoEncontradoException;
import br.com.unifecaf.sistemaautomotivo.model.Marca;
import br.com.unifecaf.sistemaautomotivo.repository.MarcaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MarcaService {

    private final MarcaRepository repository;

    public MarcaService(MarcaRepository repository) {
        this.repository = repository;
    }

    public List<Marca> listar() {
        return repository.findAll();
    }

    public Marca buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Marca não encontrada."));
    }

    public Marca cadastrar(MarcaDTO dto) {
        Marca marca = new Marca(dto.getNome().trim());
        return repository.save(marca);
    }

    public Marca atualizar(Long id, MarcaDTO dto) {
        Marca marca = buscarPorId(id);
        marca.setNome(dto.getNome().trim());
        return repository.save(marca);
    }

    public void remover(Long id) {
        Marca marca = buscarPorId(id);
        repository.delete(marca);
    }
}
