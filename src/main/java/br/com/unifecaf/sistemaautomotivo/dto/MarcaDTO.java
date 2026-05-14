package br.com.unifecaf.sistemaautomotivo.dto;

import jakarta.validation.constraints.NotBlank;

public class MarcaDTO {

    @NotBlank(message = "O nome da marca é obrigatório.")
    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
