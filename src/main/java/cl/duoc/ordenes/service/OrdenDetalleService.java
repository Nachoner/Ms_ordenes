package cl.duoc.ordenes.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.ordenes.model.OrdenDetalle;
import cl.duoc.ordenes.repository.OrdenDetalleRepository;

@Service
public class OrdenDetalleService {

    @Autowired
    private OrdenDetalleRepository ordenDetalleRepository;

    //Obtener todos los detalles
    public List<OrdenDetalle> obtenerTodos() {
        return ordenDetalleRepository.findAll();
    }

    //Obtener detalle por ID
    public Optional<OrdenDetalle> obtenerPorId(Integer id) {
        return ordenDetalleRepository.findById(id);
    }

    //Obtener detalles de una orden
    public List<OrdenDetalle> obtenerPorOrden(Integer idOrden) {
        return ordenDetalleRepository.findByOrdenId(idOrden);
    }

    //Agregar detalle
    public OrdenDetalle agregar(OrdenDetalle detalle) {
        return ordenDetalleRepository.save(detalle);
    }

    //Eliminar detalle
    public void eliminar(Integer id) {
        ordenDetalleRepository.deleteById(id);
    }
}