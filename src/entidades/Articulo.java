package entidades;
import lombok.*;
import lombok.experimental.SuperBuilder;

//import javax.persistence.Entity;
//import javax.persistence.Inheritance;
//import javax.persistence.InheritanceType;

import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@ToString
@Setter
@SuperBuilder

public abstract class Articulo  {
    protected Long id;
    protected String denominacion;

    //Va en la clase ArticuloSucursal
    //protected Double precioVenta;

    @Builder.Default
    protected Set<ImagenArticulo> imagenes = new HashSet<>();

    protected UnidadMedida unidadMedida;

//    Bidireccionalidad que no esta en el diagrama de clases
//    private Categoria categoria;
}
