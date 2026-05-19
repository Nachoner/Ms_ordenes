package cl.duoc.ordenes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.ordenes.model.OrdenDetalle;
import cl.duoc.ordenes.service.OrdenDetalleService;

@RestController
@RequestMapping("/api/v1/ordenes/detalles")
public class OrdenDetalleController {

    @Autowired
    private OrdenDetalleService ordenDetalleService;

    //Detalles de una orden
    @GetMapping
    public ResponseEntity<List<OrdenDetalle>> obtenerTodos() {
        return ResponseEntity.ok(ordenDetalleService.obtenerTodos());
    }

    //Buscar un producto especifico por su ID
    @GetMapping("/{id}")
    public ResponseEntity<OrdenDetalle> obtenerPorId(@PathVariable Integer id) {
        return ordenDetalleService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //Buscar todos los productos que tiene una orden
    @GetMapping("/orden/{idOrden}")
    public ResponseEntity<List<OrdenDetalle>> obtenerPorOrden(@PathVariable Integer idOrden) {
        return ResponseEntity.ok(ordenDetalleService.obtenerPorOrden(idOrden));
    }
}