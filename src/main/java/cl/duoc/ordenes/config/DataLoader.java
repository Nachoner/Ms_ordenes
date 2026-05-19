package cl.duoc.ordenes.config;

import java.math.BigDecimal;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import cl.duoc.ordenes.model.EstadoOrden;
import cl.duoc.ordenes.model.Orden;
import cl.duoc.ordenes.model.OrdenDetalle;
import cl.duoc.ordenes.repository.OrdenRepository;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private OrdenRepository ordenRepository;

    @Override
    public void run(String... args) throws Exception {
        if (ordenRepository.count() == 0) {

            // Orden 1 - Cliente 1 compra una MTB
            Orden orden1 = new Orden();
            orden1.setIdUsuario(1);
            orden1.setEstado(EstadoOrden.PENDIENTE);

            OrdenDetalle detalle1 = new OrdenDetalle();
            detalle1.setIdCatalogo(1);
            detalle1.setIdStock(1);
            detalle1.setCantidad(1);
            detalle1.setPrecioUnitario(new BigDecimal("850000.00"));
            detalle1.setSubtotal(new BigDecimal("850000.00"));
            detalle1.setOrden(orden1);

            orden1.setDetalles(Arrays.asList(detalle1));
            orden1.setTotal(new BigDecimal("850000.00"));
            ordenRepository.save(orden1);

            // Orden 2 - Cliente 1 compra una RUTA y una GRAVEL
            Orden orden2 = new Orden();
            orden2.setIdUsuario(1);
            orden2.setEstado(EstadoOrden.CONFIRMADA);

            OrdenDetalle detalle2 = new OrdenDetalle();
            detalle2.setIdCatalogo(2);
            detalle2.setIdStock(2);
            detalle2.setCantidad(1);
            detalle2.setPrecioUnitario(new BigDecimal("1200000.00"));
            detalle2.setSubtotal(new BigDecimal("1200000.00"));
            detalle2.setOrden(orden2);

            OrdenDetalle detalle3 = new OrdenDetalle();
            detalle3.setIdCatalogo(3);
            detalle3.setIdStock(3);
            detalle3.setCantidad(1);
            detalle3.setPrecioUnitario(new BigDecimal("950000.00"));
            detalle3.setSubtotal(new BigDecimal("950000.00"));
            detalle3.setOrden(orden2);

            orden2.setDetalles(Arrays.asList(detalle2, detalle3));
            orden2.setTotal(new BigDecimal("2150000.00"));
            ordenRepository.save(orden2);

            System.out.println("Datos de ordenes cargados correctamente");
        } else {
            System.out.println("Ya existen datos en ordenes, no se cargaron datos iniciales");
        }
    }
}
