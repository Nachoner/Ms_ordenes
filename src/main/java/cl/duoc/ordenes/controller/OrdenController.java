package cl.duoc.ordenes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.ordenes.dto.OrdenDTO;
import cl.duoc.ordenes.model.EstadoOrden;
import cl.duoc.ordenes.model.Orden;
import cl.duoc.ordenes.service.OrdenService;

@RestController
@RequestMapping("/api/v1/ordenes")
public class OrdenController {

    @Autowired
    private OrdenService ordenService;

    //Buscar todas las ordenes
    @GetMapping
    public ResponseEntity<List<OrdenDTO>> obtenerTodas() {
        List<OrdenDTO> dtos = ordenService.obtenerTodas()
            .stream()
            .map(ordenService::convertirADTO)
            .toList();
         return ResponseEntity.ok(dtos);
    }

    //Obetener por ID
    @GetMapping("/{id}")
    public ResponseEntity<OrdenDTO> obtenerPorId(@PathVariable Integer id) {
        return ordenService.obtenerPorId(id)
            .map(ordenService::convertirADTO)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    //Ordenes de un usuario
    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<OrdenDTO>> obtenerPorUsuario(@PathVariable Integer idUsuario) {
         List<OrdenDTO> dtos = ordenService.obtenerPorUsuario(idUsuario)
            .stream()
            .map(ordenService::convertirADTO)
            .toList();
         return ResponseEntity.ok(dtos);
    }

    //Ordenes por estado
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<OrdenDTO>> obtenerPorEstado(@PathVariable EstadoOrden estado) {
        List<OrdenDTO> dtos = ordenService.obtenerPorEstado(estado)
            .stream()
            .map(ordenService::convertirADTO)
            .toList();
        return ResponseEntity.ok(dtos);
    }

    //Crear orden
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Orden orden) {
        try {
             Orden nueva = ordenService.crear(orden);
             return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
         } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
         }
    }

    //Cambiar estado
    @PutMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable Integer id, @RequestBody EstadoOrden estado) {
        try {
            Orden orden = ordenService.cambiarEstado(id, estado);
            return ResponseEntity.ok(orden);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //Cancelar orden
    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<?> cancelar(@PathVariable Integer id) {
        try {
            Orden orden = ordenService.cancelar(id);
            return ResponseEntity.ok(orden);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}