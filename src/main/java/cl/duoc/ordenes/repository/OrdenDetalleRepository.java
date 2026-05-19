package cl.duoc.ordenes.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.ordenes.model.OrdenDetalle;

@Repository
public interface OrdenDetalleRepository extends JpaRepository<OrdenDetalle, Integer> {

    //Buscar todos los detalles de una orden
    List<OrdenDetalle> findByOrdenId(Integer idOrden);
}