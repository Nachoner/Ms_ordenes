package cl.duoc.ordenes.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.ordenes.client.CatalogoClient;
import cl.duoc.ordenes.client.InventarioClient;
import cl.duoc.ordenes.dto.OrdenDTO;
import cl.duoc.ordenes.model.EstadoOrden;
import cl.duoc.ordenes.model.Orden;
import cl.duoc.ordenes.model.OrdenDetalle;
import cl.duoc.ordenes.repository.OrdenRepository;

@Service
public class OrdenService {

    @Autowired
    private OrdenRepository ordenRepository;

    @Autowired
    private CatalogoClient catalogoClient;

    @Autowired
    private InventarioClient inventarioClient;

    //Obtener todas las ordenes
    public List<Orden> obtenerTodas() {
        return ordenRepository.findAll();
    }

    //Obtener orden por ID
    public Optional<Orden> obtenerPorId(Integer id) {
        return ordenRepository.findById(id);
    }

    //Obtener ordenes de un usuario
    public List<Orden> obtenerPorUsuario(Integer idUsuario) {
        return ordenRepository.findByIdUsuario(idUsuario);
    }

    //Obtener ordenes por estado
    public List<Orden> obtenerPorEstado(EstadoOrden estado) {
        return ordenRepository.findByEstado(estado);
    }

    //Crear orden
    public Orden crear(Orden orden) {
        BigDecimal total = BigDecimal.ZERO;

        for (OrdenDetalle detalle : orden.getDetalles()) {

             // Verificar que el producto existe en catalogo
            try {
                catalogoClient.obtenerPorId(detalle.getIdCatalogo());
            } catch (Exception e) {
                 throw new RuntimeException("Producto no encontrado con ID: " + detalle.getIdCatalogo());
            }

            // Verificar que el stock existe en inventario
            Map<String, Object> stock;
            try {
                 stock = inventarioClient.obtenerPorId(detalle.getIdStock());
            } catch (Exception e) {
                 throw new RuntimeException("Stock no encontrado con ID: " + detalle.getIdStock());
             }

            // Verificar que hay suficiente stock
            Integer cantidadDisponible = (Integer) stock.get("cantidad");
            if (cantidadDisponible < detalle.getCantidad()) {
                 throw new RuntimeException("Stock insuficiente. Disponible: " + cantidadDisponible);
            }

            //Descontar stock
            inventarioClient.descontarStock(detalle.getIdStock(), detalle.getCantidad());

            BigDecimal subtotal = detalle.getPrecioUnitario()
                    .multiply(BigDecimal.valueOf(detalle.getCantidad()));
            detalle.setSubtotal(subtotal);
            detalle.setOrden(orden);
            total = total.add(subtotal);
        }

         orden.setTotal(total);
        orden.setEstado(EstadoOrden.PENDIENTE);
        return ordenRepository.save(orden);
    }

    //Cambiar estado
    public Orden cambiarEstado(Integer id, EstadoOrden nuevoEstado) {
        Orden orden = ordenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con ID: " + id));
        orden.setEstado(nuevoEstado);
        return ordenRepository.save(orden);
    }

    //Cancelar orden
    public Orden cancelar(Integer id) {
        Orden orden = ordenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con ID: " + id));

        if (orden.getEstado() == EstadoOrden.ENTREGADA) {
            throw new RuntimeException("No se puede cancelar una orden ya entregada");
        }

        orden.setEstado(EstadoOrden.CANCELADA);
        return ordenRepository.save(orden);
    }

    //DTO
    public OrdenDTO convertirADTO(Orden orden) {
        OrdenDTO dto = new OrdenDTO();
            dto.setId(orden.getId());
            dto.setIdUsuario(orden.getIdUsuario());
            dto.setEstado(orden.getEstado());
            dto.setTotal(orden.getTotal());
        return dto;
    }

}