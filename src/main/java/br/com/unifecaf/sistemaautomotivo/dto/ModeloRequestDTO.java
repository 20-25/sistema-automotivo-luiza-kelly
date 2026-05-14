package br.com.unifecaf.sistemaautomotivo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ModeloRequestDTO {

    @NotBlank(message = "O nome do modelo é obrigatório.")
    private String nome;

    @NotNull(message = "O id da marca é obrigatório.")
    private Long marcaId;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getMarcaId() {
        return marcaId;
    }

    public void setMarcaId(Long marcaId) {
        this.marcaId = marcaId;
    }
}
