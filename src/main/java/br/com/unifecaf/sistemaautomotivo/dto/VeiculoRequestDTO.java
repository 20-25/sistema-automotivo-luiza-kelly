package br.com.unifecaf.sistemaautomotivo.dto;

import br.com.unifecaf.sistemaautomotivo.model.StatusVeiculo;
import br.com.unifecaf.sistemaautomotivo.model.TipoVeiculo;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class VeiculoRequestDTO {

    @NotNull(message = "O id do modelo é obrigatório.")
    private Long modeloId;

    @NotNull(message = "O ano de fabricação é obrigatório.")
    @Min(value = 1900, message = "Ano inválido.")
    private Integer anoFabricacao;

    @NotBlank(message = "A cor é obrigatória.")
    private String cor;

    @NotNull(message = "O preço é obrigatório.")
    @DecimalMin(value = "0.0", inclusive = false, message = "O preço deve ser maior que zero.")
    private BigDecimal preco;

    @NotNull(message = "A quilometragem é obrigatória.")
    @Min(value = 0, message = "Quilometragem inválida.")
    private Integer quilometragem;

    @NotNull(message = "O status é obrigatório.")
    private StatusVeiculo status;

    @NotNull(message = "O tipo é obrigatório.")
    private TipoVeiculo tipo;

    public Long getModeloId() { return modeloId; }
    public void setModeloId(Long modeloId) { this.modeloId = modeloId; }
    public Integer getAnoFabricacao() { return anoFabricacao; }
    public void setAnoFabricacao(Integer anoFabricacao) { this.anoFabricacao = anoFabricacao; }
    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }
    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }
    public Integer getQuilometragem() { return quilometragem; }
    public void setQuilometragem(Integer quilometragem) { this.quilometragem = quilometragem; }
    public StatusVeiculo getStatus() { return status; }
    public void setStatus(StatusVeiculo status) { this.status = status; }
    public TipoVeiculo getTipo() { return tipo; }
    public void setTipo(TipoVeiculo tipo) { this.tipo = tipo; }
}
