package entidades;
import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@SuperBuilder
public class ArticuloInsumo extends Articulo {
    private Double precioCompra;

    //Va en la clase ArticuloSucursal
//  private Integer stockActual;

    private Integer stockMinimo;

    //No esta en el diagrama de clases pero lo agrego el profesor
    private Integer stockMaximo;

    private Boolean esParaElaborar;
}
