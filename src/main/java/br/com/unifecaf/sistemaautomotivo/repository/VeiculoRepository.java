package br.com.unifecaf.sistemaautomotivo.repository;

import br.com.unifecaf.sistemaautomotivo.model.StatusVeiculo;
import br.com.unifecaf.sistemaautomotivo.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    @Query("""
            SELECT v FROM Veiculo v
            JOIN FETCH v.modelo mo
            JOIN FETCH mo.marca ma
            WHERE (:marcaId IS NULL OR ma.id = :marcaId)
              AND (:modeloId IS NULL OR mo.id = :modeloId)
              AND (:anoMinimo IS NULL OR v.anoFabricacao >= :anoMinimo)
              AND (:anoMaximo IS NULL OR v.anoFabricacao <= :anoMaximo)
              AND (:precoMaximo IS NULL OR v.preco <= :precoMaximo)
              AND (:status IS NULL OR v.status = :status)
            ORDER BY ma.nome, mo.nome, v.anoFabricacao DESC
            """)
    List<Veiculo> filtrar(
            @Param("marcaId") Long marcaId,
            @Param("modeloId") Long modeloId,
            @Param("anoMinimo") Integer anoMinimo,
            @Param("anoMaximo") Integer anoMaximo,
            @Param("precoMaximo") BigDecimal precoMaximo,
            @Param("status") StatusVeiculo status
    );
}
