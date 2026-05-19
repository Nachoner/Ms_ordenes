package cl.duoc.ordenes.client;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "inventario", url = "http://localhost:8803")
public interface InventarioClient {

    @GetMapping("/api/v1/inventario/{id}")
    Map<String, Object> obtenerPorId(@PathVariable Integer id);

    @PutMapping("/api/v1/inventario/{id}/descontar")
    void descontarStock(@PathVariable Integer id, @RequestParam Integer cantidad);

}