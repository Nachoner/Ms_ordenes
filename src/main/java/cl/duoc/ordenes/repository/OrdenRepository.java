package cl.duoc.ordenes.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.ordenes.model.EstadoOrden;
import cl.duoc.ordenes.model.Orden;

@Repository
public interface OrdenRepository extends JpaRepository<Orden, Integer> {

    //Buscar todas las ordenes de un usuario
    List<Orden> findByIdUsuario(Integer idUsuario);

    //Buscar por estado
    List<Orden> findByEstado(EstadoOrden estado);

    //Buscar ordenes de un usuario por estado
    List<Orden> findByIdUsuarioAndEstado(Integer idUsuario, EstadoOrden estado);
}