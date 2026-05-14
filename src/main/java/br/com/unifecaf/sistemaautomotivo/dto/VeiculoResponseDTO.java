package br.com.unifecaf.sistemaautomotivo.dto;

import br.com.unifecaf.sistemaautomotivo.model.StatusVeiculo;
import br.com.unifecaf.sistemaautomotivo.model.TipoVeiculo;
import br.com.unifecaf.sistemaautomotivo.model.Veiculo;
import java.math.BigDecimal;

public class VeiculoResponseDTO {

    private Long id;
    private String marca;
    private String modelo;
    private Integer anoFabricacao;
    private String cor;
    private BigDecimal preco;
    private Integer quilometragem;
    private StatusVeiculo status;
    private TipoVeiculo tipo;

    public VeiculoResponseDTO(Veiculo veiculo) {
        this.id = veiculo.getId();
        this.marca = veiculo.getModelo().getMarca().getNome();
        this.modelo = veiculo.getModelo().getNome();
        this.anoFabricacao = veiculo.getAnoFabricacao();
        this.cor = veiculo.getCor();
        this.preco = veiculo.getPreco();
        this.quilometragem = veiculo.getQuilometragem();
        this.status = veiculo.getStatus();
        this.tipo = veiculo.getTipo();
    }

    public Long getId() { return id; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public Integer getAnoFabricacao() { return anoFabricacao; }
    public String getCor() { return cor; }
    public BigDecimal getPreco() { return preco; }
    public Integer getQuilometragem() { return quilometragem; }
    public StatusVeiculo getStatus() { return status; }
    public TipoVeiculo getTipo() { return tipo; }
}
