package cl.duoc.ordenes.client;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "catalogo", url = "http://localhost:8802")
public interface CatalogoClient {

    @GetMapping("/api/v1/catalogo/{id}")
    Map<String, Object> obtenerPorId(@PathVariable Integer id);
}