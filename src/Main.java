import entidades.*;
import repositorios.InMemoryRepository;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println("--------------------TRAZA 1--------------------");
        // Inicializar repositorios
        // Directamente lo hacemos del tipo empresa ya que al aplicar la navegabilidad al guardar el objeto empresa vamos a guardar tambientodo lo que este relacionada a ella
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();

        //Creamos el pais
        Pais argentina = Pais.builder()
                .nombre("Argentina").
                build();

        // Crear provincias y localidades
        Provincia buenosAires = Provincia.builder()
                .id(1L)
                .nombre("Buenos Aires")
                .pais(argentina)
                .build();

        Localidad caba = Localidad.builder()
                .id(1L)
                .nombre("CABA")
                .provincia(buenosAires)
                .build();

        Domicilio domicilio1 = Domicilio.builder()
                .id(1L)
                .calle("Calle 1")
                .numero(100)
                .cp(1000)
                .piso(1)
                .nroDpto(1)
                .localidad(caba)
                .build();

        Localidad laPlata = Localidad.builder()
                .id(2L)
                .nombre("La Plata")
                .provincia(buenosAires)
                .build();

        Domicilio domicilio2 = Domicilio.builder()
                .id(2L)
                .calle("Calle 2")
                .numero(200)
                .cp(2000)
                .piso(2)
                .nroDpto(2)
                .localidad(laPlata)
                .build();


        Provincia cordoba = Provincia.builder()
                .id(2L)
                .nombre("Córdoba")
                .pais(argentina)
                .build();

        Localidad cordobaCapital = Localidad.builder()
                .id(3L)
                .nombre("Córdoba Capital")
                .provincia(cordoba)
                .build();

        Domicilio domicilio3 = Domicilio.builder()
                .id(3L)
                .calle("Calle 3")
                .numero(300)
                .cp(3000)
                .piso(3)
                .nroDpto(3)
                .localidad(cordobaCapital)
                .build();


        Localidad villaCarlosPaz = Localidad.builder()
                .id(4L)
                .nombre("Villa Carlos Paz")
                .provincia(cordoba)
                .build();


        Domicilio domicilio4 = Domicilio.builder()
                .id(4L)
                .calle("Calle 4")
                .numero(400)
                .cp(4000)
                .piso(4)
                .nroDpto(4)
                .localidad(villaCarlosPaz)
                .build();


        // Crear sucursales para Buenos Aires
        Sucursal sucursal1 = Sucursal.builder()
                .id(1L)
                .nombre("Sucursal 1")
                .horarioApertura(LocalTime.of(9, 0))
                //ver como usa el .of para asignar la hora
                .horarioCierre(LocalTime.of(18, 0))
                .esCasaMatriz(true)
                .domicilio(domicilio1)
                .build();

        Sucursal sucursal2 = Sucursal.builder()
                .id(2L)
                .nombre("Sucursal 2")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(18, 0))
                .esCasaMatriz(false)
                .domicilio(domicilio2)
                .build();


        // Crear Sucursales Para Cordoba
        Sucursal sucursal3 = Sucursal.builder()
                .id(3L)
                .nombre("Sucursal 3")
                .horarioApertura(LocalTime.of(8, 0))
                .horarioCierre(LocalTime.of(20, 30))
                .esCasaMatriz(true)
                .domicilio(domicilio3)
                .build();

        Sucursal sucursal4 = Sucursal.builder()
                .id(4L)
                .nombre("Sucursal 4")
                .horarioApertura(LocalTime.of(8, 0))
                .horarioCierre(LocalTime.of(20, 30))
                .esCasaMatriz(false)
                .domicilio(domicilio4)
                .build();


        // Crear empresas y asociar sucursales
        Empresa empresa1 = Empresa.builder()
                .nombre("Empresa 1")
                .razonSocial("Razon Social 1")
                .cuit("30847267463")
                .cuil(12345678901L)
                //inicializá el atributo sucursales con un conjunto mutable (HashSet) que contiene sucursal1 y sucursal2."
                //el set solo no permitiria modificar la lista
                //al castearlo con new HashSet pertime que sea mutable
                .sucursales(new HashSet<>(Set.of(sucursal1, sucursal2)))
                .build();

        Empresa empresa2 = Empresa.builder()
                .nombre("Empresa 2")
                .razonSocial("Razon Social 2")
                .cuit("30394829008")
                .cuil(22225678901L)
                .sucursales(new HashSet<>(Set.of(sucursal3, sucursal4)))
                .build();

        Empresa empresa3 = Empresa.builder()
                .nombre("Empresa 3")
                .razonSocial("Razon Social 3")
                .cuit("34576529010")
                .cuil(22225456231L)
                .build();

        // Guardar empresas en el repositorio
        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);
        empresaRepository.save(empresa3);

        // Mostrar todas las empresas
        System.out.println("Todas las empresas:");
        List<Empresa> todasLasEmpresas = empresaRepository.findAll();
        todasLasEmpresas.forEach(System.out::println);//estilo de programacion funcional
        //Acá "empresa -> System.out.println(empresa)" es una función anónima (lambda) que recibe un empresa y ejecuta System.out.println(empresa)
        //directamente no pongo empresa -->, y con los :: digo por cada elemento que me pasa el forEach, llamá al metodo println de System.out
        //Equivale a pasar una función que reciba un objeto y lo imprima con System.out.println.
        //Por cada empresa en la lista todasLasEmpresas, llamá a System.out.println para imprimirla en consola.


        // Buscar empresa por ID
        Optional<Empresa> empresaEncontrada = empresaRepository.findById(1L);
        empresaEncontrada.ifPresent(e -> System.out.println("\nEmpresa encontrada por ID 1: " + e));
        //ifPresente en un metodo de la clase Optional
        //"e" es el parametro de tipo Empresa
        //seria lo mismo que hacer esto(sin mensaje extra): empresaEncontrada.ifPresent(System.out::println);

        // Buscar empresa por nombre
        List<Empresa> empresasPorNombre = empresaRepository.genericFindByField("nombre", "Empresa 1");
        System.out.println("\nEmpresas con nombre 'Empresa 1':");
        empresasPorNombre.forEach(System.out::println);

        // Actualizar empresa por ID
        Empresa empresaActualizada = Empresa.builder()
                .id(1L)
                .nombre("Empresa 1 Actualizada")
                .razonSocial("Razon Social 1 Actualizada")
                .cuit("30847267463")
                .cuil(90876543211L)
                .sucursales(empresa1.getSucursales())
                .build();

        empresaRepository.genericUpdate(1L, empresaActualizada);
        Optional<Empresa> empresaVerificada = empresaRepository.findById(1L);
        empresaVerificada.ifPresent(e -> System.out.println("\nEmpresa después de la actualización: " + e));

        // Eliminar empresa por ID
        empresaRepository.genericDelete(3L);
        Optional<Empresa> empresaEliminada = empresaRepository.findById(3L);
        //Como ya fue eliminada, findById(3L) devuelve un Optional.empty()
        if (empresaEliminada.isEmpty()) {
            System.out.println("\nLa empresa con ID 3 ha sido eliminada.");
        }


        //si hacia lo siguiente, podia mostrar la empresa que fue eliminada del HashMap:
        //Optional<Empresa> empresaEliminada = empresaRepository.genericDelete(3L);
        //empresaEliminada.ifPresent(e ->
        //    System.out.println("Se eliminó la empresa: " + e)
        //);



        // Mostrar todas las empresas restantes
        System.out.println("\nTodas las empresas después de la eliminación:");
        List<Empresa> empresasRestantes = empresaRepository.findAll();
        empresasRestantes.forEach(System.out::println);


        // Mostrar las sucursales de una empresa determinada
        Optional<Empresa> empresa = empresaRepository.findById(empresa2.getId());
        if (empresa.isPresent()) {
            System.out.println("\nSucursales de la empresa con ID " + empresa2.getId() + ":");

            Set<Sucursal> sucursales = empresa.get().getSucursales();
            //empresa.get() devuelve la empresa real dentro del Optional y getSucursales() devuelve el conjunto de sucursales asociadas a esa empresa.

            sucursales.forEach(System.out::println);
        } else {
            System.out.println("\nEmpresa con ID " + empresa2.getId() + " no encontrada.");
        }


        System.out.println("\n--------------------TRAZA 2--------------------");
        // Inicializar repositorios
        InMemoryRepository<Categoria> categoriaRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloInsumo> articuloInsumoRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloManufacturado> articuloManufacturadoRepository = new InMemoryRepository<>();
        InMemoryRepository<UnidadMedida> unidadMedidaRepository = new InMemoryRepository<>();

        // Crear categorías
        Categoria pizzas = Categoria.builder().denominacion("Pizzas").esInsumo(false).build();
        Categoria sandwiches = Categoria.builder().denominacion("Sandwiches").esInsumo(false).build();
        Categoria bebidas = Categoria.builder().denominacion("Bebidas").esInsumo(false).build();
        Categoria insumos = Categoria.builder().denominacion("Insumos").esInsumo(true).build();

        System.out.println("Guardamos las categorias:");
        categoriaRepository.save(pizzas);
        categoriaRepository.save(sandwiches);
        categoriaRepository.save(bebidas);
        categoriaRepository.save(insumos);

        // Crear unidades de medida
        UnidadMedida kg = UnidadMedida.builder().denominacion("Kg").build();
        UnidadMedida litro = UnidadMedida.builder().denominacion("Litro").build();
        UnidadMedida gramos = UnidadMedida.builder().denominacion("Gramos").build();
        UnidadMedida porciones = UnidadMedida.builder().denominacion("Porciones").build();

        System.out.println("\nGuardamos las Unidades de Medida:");
        unidadMedidaRepository.save(kg);
        unidadMedidaRepository.save(litro);
        unidadMedidaRepository.save(gramos);
        unidadMedidaRepository.save(porciones);

        // Crear artículos insumos
        ArticuloInsumo sal = ArticuloInsumo.builder()
                .denominacion("Sal")
                .precioCompra(1.0)
//                .stockActual(100)
                .stockMinimo(10)
                .stockMaximo(200)
                .esParaElaborar(true)
                .unidadMedida(gramos)
//                .categoria(insumos)
                .build();

        ArticuloInsumo harina = ArticuloInsumo.builder()
                .denominacion("Harina")
                .precioCompra(0.5)
//                .stockActual(50)
                .stockMinimo(5)
                .stockMaximo(100)
                .esParaElaborar(true)
                .unidadMedida(kg)
//                .categoria(insumos)
                .build();

        ArticuloInsumo aceite = ArticuloInsumo.builder()
                .denominacion("Aceite")
                .precioCompra(3.0)
//                .stockActual(30)
                .stockMinimo(3)
                .stockMaximo(60)
                .esParaElaborar(true)
                .unidadMedida(litro)
//                .categoria(insumos)
                .build();

        ArticuloInsumo carne = ArticuloInsumo.builder()
                .denominacion("Carne")
                .precioCompra(5.0)
//                .stockActual(20)
                .stockMinimo(2)
                .stockMaximo(40)
                .esParaElaborar(true)
                .unidadMedida(kg)
//                .categoria(insumos)
                .build();

        System.out.println("\nGuardamos los Insumos:");
        articuloInsumoRepository.save(sal);
        articuloInsumoRepository.save(harina);
        articuloInsumoRepository.save(aceite);
        articuloInsumoRepository.save(carne);

        // Crear imágenes para los artículos
        ImagenArticulo img1 = ImagenArticulo.builder().
                name("HawaianaPizza1").url("http://example.com/pizza1").build();
        ImagenArticulo img2 = ImagenArticulo.builder().name("HawaianaPizza2").url("http://example.com/pizza2").build();
        ImagenArticulo img3 = ImagenArticulo.builder().name("HawaianaPizza3").url("http://example.com/pizza3").build();
        ImagenArticulo img4 = ImagenArticulo.builder().name("LomoCompletoLomo1").url("http://example.com/lomo1").build();
        ImagenArticulo img5 = ImagenArticulo.builder().name("LomoCompletoLomo2").url("http://example.com/lomo2").build();
        ImagenArticulo img6 = ImagenArticulo.builder().name("LomoCompletoLomo3").url("http://example.com/lomo3").build();

        // Crear detalles de artículos manufacturados
        ArticuloManufacturadoDetalle detalle1PizzaHawaina = ArticuloManufacturadoDetalle.builder()
                .cantidad(1)
                .articuloInsumo(sal)
                .build();

        ArticuloManufacturadoDetalle detalle2PizzaHawaina = ArticuloManufacturadoDetalle.builder()
                .cantidad(2)
                .articuloInsumo(harina)
                .build();

        ArticuloManufacturadoDetalle detalle3PizzaHawaina = ArticuloManufacturadoDetalle.builder()
                .cantidad(1)
                .articuloInsumo(aceite)
                .build();

        ArticuloManufacturadoDetalle detalle1LomoCompleto = ArticuloManufacturadoDetalle.builder()
                .cantidad(1)
                .articuloInsumo(sal)
                .build();

        ArticuloManufacturadoDetalle detalle2LomoCompleto = ArticuloManufacturadoDetalle.builder()
                .cantidad(1)
                .articuloInsumo(aceite)
                .build();

        ArticuloManufacturadoDetalle detalle3LomoCompleto = ArticuloManufacturadoDetalle.builder()
                .cantidad(2)
                .articuloInsumo(carne)
                .build();

        // Crear artículos manufacturados
        ArticuloManufacturado pizzaHawaina = ArticuloManufacturado.builder()
                .denominacion("Pizza Hawaina")
//                .precioVenta(12.0)
                .descripcion("Pizza con piña y jamón")
                .tiempoEstimadoMinutos(20)
                .preparacion("Hornear por 20 minutos")
//                .categoria(pizzas)
                .unidadMedida(kg)
                .imagenes(new HashSet<>(Set.of(img1, img2, img3)))
                .articuloManufacturadoDetalles(new HashSet<>(Set.of(detalle1PizzaHawaina, detalle2PizzaHawaina, detalle3PizzaHawaina)))
                .build();

        ArticuloManufacturado lomoCompleto = ArticuloManufacturado.builder()
                .denominacion("Lomo Completo")
//                .precioVenta(15.0)
                .descripcion("Lomo completo con todos los ingredientes")
                .tiempoEstimadoMinutos(25)
                .preparacion("Cocinar a la parrilla por 25 minutos")
//                .categoria(sandwiches)
                .unidadMedida(kg)
                .imagenes(new HashSet<>(Set.of(img4, img5, img6)))
                .articuloManufacturadoDetalles(new HashSet<>(Set.of(detalle1LomoCompleto, detalle2LomoCompleto, detalle3LomoCompleto)))
                .build();

        System.out.println("\nGuardamos los Articulos Manufacturados:");
        articuloManufacturadoRepository.save(pizzaHawaina);
        articuloManufacturadoRepository.save(lomoCompleto);

        // Mostrar todas las categorías
        System.out.println("\nTodas las categorías:");
        List<Categoria> todasLasCategorias = categoriaRepository.findAll();
        todasLasCategorias.forEach(System.out::println);

        // Mostrar todos los artículos insumos
        System.out.println("\nTodos los artículos insumos:");
        List<ArticuloInsumo> todosLosArticulosInsumos = articuloInsumoRepository.findAll();
        todosLosArticulosInsumos.forEach(System.out::println);

        // Mostrar todos los artículos manufacturados
        System.out.println("\nTodos los artículos manufacturados:");
        List<ArticuloManufacturado> todosLosArticulosManufacturados = articuloManufacturadoRepository.findAll();
        todosLosArticulosManufacturados.forEach(System.out::println);

        // Buscar un artículo manufacturado por ID
        Optional<ArticuloManufacturado> articuloEncontrado = articuloManufacturadoRepository.findById(1L);
        articuloEncontrado.ifPresent(a -> System.out.println("\nArtículo manufacturado encontrado por ID 1: " + a));

        // Actualizar un artículo manufacturado por ID
        ArticuloManufacturado pizzaHawainaActualizada = ArticuloManufacturado.builder()

                .id(1L)
                .denominacion("Pizza Hawaina Actualizada")
//                .precioVenta(14.0)
                .descripcion("Pizza con piña, jamón y queso extra")
                .tiempoEstimadoMinutos(22)
                .preparacion("Hornear por 22 minutos")
//                .categoria(pizzas)
                .unidadMedida(kg)
                .imagenes(new HashSet<>(Set.of(img1, img2, img3)))
                .articuloManufacturadoDetalles(new HashSet<>(Set.of(detalle1PizzaHawaina, detalle2PizzaHawaina, detalle3PizzaHawaina)))
                .build();

        articuloManufacturadoRepository.genericUpdate(1L, pizzaHawainaActualizada);
        Optional<ArticuloManufacturado> articuloVerificado = articuloManufacturadoRepository.findById(1L);
        articuloVerificado.ifPresent(a -> System.out.println("\nArtículo manufacturado después de la actualización: " + a));

        // Eliminar un artículo manufacturado por ID
        articuloManufacturadoRepository.genericDelete(1L);
        Optional<ArticuloManufacturado> articuloEliminado = articuloManufacturadoRepository.findById(1L);
        if (articuloEliminado.isEmpty()) {
            System.out.println("\nEl artículo manufacturado con ID 1 ha sido eliminado.");
        }

        // Mostrar todos los artículos manufacturados restantes
        System.out.println("Todos los artículos manufacturados restantes:");
        todosLosArticulosManufacturados = articuloManufacturadoRepository.findAll();
        todosLosArticulosManufacturados.forEach(System.out::println);


        System.out.println("\n------------INTEGRACIÓN TRAZA 1 Y 2------------");
         //Inicializo repositorios
        InMemoryRepository<ArticuloSucursal> articulosSucursalRepository = new InMemoryRepository<>();


// ARTICULOS EN SUCURSAL 1 (empresa 1)
        ArticuloSucursal pizzaSucursal1 = ArticuloSucursal.builder()
                .id(1L)
                .precioVenta(15.0)
                .stockActual(18)
                .sucursal(sucursal1) // Sucursal de empresa1
                .articulo(pizzaHawaina)
                .build();

        ArticuloSucursal lomoSucursal1 = ArticuloSucursal.builder()
                .id(2L)
                .precioVenta(16.0)
                .stockActual(10)
                .sucursal(sucursal1) // Sucursal de empresa1
                .articulo(lomoCompleto)
                .build();

        ArticuloSucursal harinaSucursal1 = ArticuloSucursal.builder()
                .id(3L)
                .precioVenta(2.2)
                .stockActual(60)
                .sucursal(sucursal1) // Sucursal de empresa1
                .articulo(harina)
                .build();


// ARTICULOS EN SUCURSAL 2 (empresa 1)
        ArticuloSucursal pizzaSucursal2 = ArticuloSucursal.builder()
                .id(4L)
                .precioVenta(16.0)
                .stockActual(20)
                .sucursal(sucursal2) // sucursal de Buenos Aires (empresa1)
                .articulo(pizzaHawaina)
                .build();

        ArticuloSucursal lomoSucursal2 = ArticuloSucursal.builder()
                .id(5L)
                .precioVenta(17.0)
                .stockActual(5)
                .sucursal(sucursal2) // sucursal de Buenos Aires (empresa1)
                .articulo(lomoCompleto)
                .build();

        ArticuloSucursal harinaSucursal2 = ArticuloSucursal.builder()
                .id(6L)
                .precioVenta(1.5)
                .stockActual(100)
                .sucursal(sucursal2) // sucursal de Buenos Aires (empresa1)
                .articulo(harina)
                .build();


// ARTICULOS EN SUCURSAL 3 (empresa 2)
        ArticuloSucursal pizzaSucursal3 = ArticuloSucursal.builder()
                .id(7L)
                .precioVenta(14.0)
                .stockActual(15)
                .sucursal(sucursal3) // Córdoba (empresa2)
                .articulo(pizzaHawaina)
                .build();

        ArticuloSucursal lomoSucursal3 = ArticuloSucursal.builder()
                .id(8L)
                .precioVenta(14.5)
                .stockActual(12)
                .sucursal(sucursal3) // Córdoba (empresa2)
                .articulo(lomoCompleto)
                .build();

        ArticuloSucursal harinaSucursal3 = ArticuloSucursal.builder()
                .id(9L)
                .precioVenta(2.0)
                .stockActual(80)
                .sucursal(sucursal3) // Córdoba (empresa2)
                .articulo(harina)
                .build();


// ARTICULOS EN SUCURSAL 4 (empresa 2)
        ArticuloSucursal pizzaSucursal4 = ArticuloSucursal.builder()
                .id(10L)
                .precioVenta(13.5)
                .stockActual(10)
                .sucursal(sucursal4) // Córdoba (empresa2)
                .articulo(pizzaHawaina)
                .build();

        ArticuloSucursal lomoSucursal4 = ArticuloSucursal.builder()
                .id(11L)
                .precioVenta(15.0)
                .stockActual(8)
                .sucursal(sucursal4) // Córdoba (empresa2)
                .articulo(lomoCompleto)
                .build();

        ArticuloSucursal harinaSucursal4 = ArticuloSucursal.builder()
                .id(12L)
                .precioVenta(1.8)
                .stockActual(120)
                .sucursal(sucursal4) // Córdoba (empresa2)
                .articulo(harina)
                .build();

        System.out.println("Guardamos las asociaciones entre Articulo y Sucursal");
        articulosSucursalRepository.save(pizzaSucursal1);
        articulosSucursalRepository.save(lomoSucursal1);
        articulosSucursalRepository.save(harinaSucursal1);
        articulosSucursalRepository.save(pizzaSucursal2);
        articulosSucursalRepository.save(lomoSucursal2);
        articulosSucursalRepository.save(harinaSucursal2);
        articulosSucursalRepository.save(pizzaSucursal3);
        articulosSucursalRepository.save(lomoSucursal3);
        articulosSucursalRepository.save(harinaSucursal3);
        articulosSucursalRepository.save(pizzaSucursal4);
        articulosSucursalRepository.save(lomoSucursal4);
        articulosSucursalRepository.save(harinaSucursal4);


// LISTA TOTAL DE ARTICULOS POR SUCURSAL
        System.out.println("\nMostramos todos los ArticuloSucursal");
        List<ArticuloSucursal> articulosSucursal = articulosSucursalRepository.findAll();
        articulosSucursal.forEach(System.out::println);



// Mostrar todos los artículos disponibles
        System.out.println("\nArtículos por sucursal:");
        for (Sucursal suc : List.of(sucursal1, sucursal2, sucursal3, sucursal4)) {
            System.out.println("\nSucursal: " + suc.getNombre());

            for (ArticuloSucursal as : articulosSucursal) {
                if (as.getSucursal().equals(suc)) {
                    System.out.println("  " + as.getArticulo().getDenominacion()
                            + " | Precio: " + as.getPrecioVenta()
                            + " | Stock: " + as.getStockActual());
                }
            }
        }



        System.out.println("\nPrecios de Lomos por Empresa y Sucursal:");

        for (Empresa emp : empresaRepository.findAll()) {
            System.out.println("Empresa: " + emp.getNombre());

            // Recorro cada sucursal de la empresa
            for (Sucursal suc : emp.getSucursales()) {

                // Recorro todos los ArticuloSucursal para encontrar los lomos de esta sucursal
                for (ArticuloSucursal as : articulosSucursal) {

                    // Chequeo que sea Lomo
                    if (as.getArticulo().getDenominacion().toLowerCase().contains("lomo")) {

                        // Chequeo que pertenezca a la sucursal actual
                        if (as.getSucursal().equals(suc)) {
                            System.out.println("  Sucursal: " + suc.getNombre() +
                                    " | Precio Lomo: " + as.getPrecioVenta());
                        }
                    }
                }
            }
        }



// Sucursal con menor precio para Pizza en cada empresa
        System.out.println("\nSucursal con menor precio de Pizza por Empresa:");

// Recorremos todas las empresas del repositorio
        for (Empresa emp : empresaRepository.findAll()) {

            // Creamos un "stream" de todos los ArticuloSucursal
            // Un "stream" es como un flujo de datos que permite aplicar operaciones de forma funcional:
            // - filtrar (filter)
            // - transformar (map)
            // - ordenar (sorted)
            // - reducir a un único resultado (min, max, reduce)
            ArticuloSucursal menorPizza = articulosSucursal.stream()
                    // Filtramos solo los artículos cuyo nombre contenga "pizza"
                    .filter(as -> as.getArticulo().getDenominacion().toLowerCase().contains("pizza"))
                    // Filtramos solo los artículos que pertenecen a alguna sucursal de la empresa actual
                    .filter(as -> emp.getSucursales().contains(as.getSucursal()))
                    // Tomamos el artículo con el precio más bajo
                    .min((a1, a2) -> a1.getPrecioVenta().compareTo(a2.getPrecioVenta()))
                    // Si no hay artículos, devolvemos null
                    .orElse(null);

            // Imprimimos el resultado si encontramos alguna pizza
            if (menorPizza != null) {
                System.out.println("Empresa: " + emp.getNombre() +
                        " | Sucursal: " + menorPizza.getSucursal().getNombre() +
                        " | Precio Pizza: " + menorPizza.getPrecioVenta());
            }
            // Si no encontramos ninguna pizza para esta empresa
            else {
                System.out.println("Empresa: " + emp.getNombre() + " | No tiene pizzas cargadas.");
            }
        }




    }
}