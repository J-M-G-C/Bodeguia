package pe.edu.cibertec.puntoutil.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.cibertec.puntoutil.entity.Venta;

import java.util.List;
import java.util.Optional;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {

    @Override
    @EntityGraph(attributePaths = {
            "detalles",
            "detalles.producto",
            "detalles.producto.categoria"
    })
    List<Venta> findAll();

    @Override
    @EntityGraph(attributePaths = {
            "detalles",
            "detalles.producto",
            "detalles.producto.categoria"
    })
    Optional<Venta> findById(Long id);
}