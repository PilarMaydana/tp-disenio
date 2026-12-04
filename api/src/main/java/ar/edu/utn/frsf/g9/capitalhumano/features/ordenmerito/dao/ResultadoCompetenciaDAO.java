package ar.edu.utn.frsf.g9.capitalhumano.features.ordenmerito.dao;

import ar.edu.utn.frsf.g9.capitalhumano.features.cuestionario.model.ResultadoCompetencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ResultadoCompetenciaDAO extends JpaRepository<ResultadoCompetencia, Long> {

    @Query("""
        SELECT rc
        FROM ResultadoCompetencia rc
        JOIN FETCH rc.resultado r
        JOIN FETCH rc.caracteristicaPuesto cp
        JOIN FETCH cp.competencia
        WHERE r.cuestionario.id IN :cuestionarioIds
    """)
    List<ResultadoCompetencia> findByCuestionarioIdIn(@Param("cuestionarioIds") List<Long> cuestionarioIds);
}
