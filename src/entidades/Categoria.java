package entidades;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@SuperBuilder
public class Categoria {
    private Long id;
    private String denominacion;

    //Atributo agregado por el profesor
    private boolean esInsumo;

    @Builder.Default
    private Set<Articulo> articulos = new HashSet<>();


    //Recursion no representada en el diagrama de clases pero usada para explicar
//    @Builder.Default
//    private Set<Categoria> subCategorias = new HashSet<>();
//    private Categoria categoriaPadre;
}
