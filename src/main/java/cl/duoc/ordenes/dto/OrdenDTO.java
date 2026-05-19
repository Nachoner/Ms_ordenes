package cl.duoc.ordenes.dto;

import java.math.BigDecimal;

import cl.duoc.ordenes.model.EstadoOrden;
import lombok.Data;

@Data
public class OrdenDTO {

    private Integer id;
    private Integer idUsuario;
    private EstadoOrden estado;
    private BigDecimal total;
}