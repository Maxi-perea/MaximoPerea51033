package entidades;
import lombok.*;
import lombok.experimental.SuperBuilder;


@AllArgsConstructor
@NoArgsConstructor
@ToString
@Setter
@Getter
@SuperBuilder

public class ArticuloSucursal {
    private Long id;
    protected Double precioVenta;
    protected Integer stockActual;

    private Sucursal sucursal;
    private Articulo articulo;

}
