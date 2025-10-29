package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*; 
//Agregamos esto para los archivos
import java.io.*;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

//Archivos
import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;


//Excepciones
import uniandes.dpoo.hamburguesas.excepciones.HamburguesaException;
import uniandes.dpoo.hamburguesas.excepciones.IngredienteRepetidoException;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.ProductoFaltanteException;
import uniandes.dpoo.hamburguesas.excepciones.ProductoRepetidoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;



public class RestauranteTest
{
    
    //Ingredientes
    private Ingrediente ingrediente_1;
    private Ingrediente ingrediente_2;


    //Productobase - Producto menu
    private ProductoMenu producto_menu_1;
    private ProductoMenu producto_menu_2;

   
    //Combos
    private Combo combo_1;

    
    //Un restaurante
    private Restaurante restaurante_1;
    
    private double DESCUENTO = 0.25;

    @BeforeEach
    void setUp( ) throws Exception
    {
    	//Creamos los productos
    	producto_menu_1 = new ProductoMenu( "café", 1000 );
    	producto_menu_2 = new ProductoMenu( "pan", 500 );
    	
    	
    	//Creamos los ingredientes
    	ingrediente_1 = new Ingrediente("suero", 1500);
    	ingrediente_2 = new Ingrediente("mantequilla", 1500);
    	
    	//Crear combos
    	ArrayList<ProductoMenu> lista = new ArrayList<>();
    	lista.add(producto_menu_1);
    	lista.add(producto_menu_2);
    	combo_1 = new Combo("combo_1",DESCUENTO, lista);    	
    	
    	//Creamos un restaurante
    	restaurante_1 = new Restaurante();
    	
    	
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    	//eliminamos todos los archivos creados despues de cada test
        File carpeta = new File("facturas");

        if (carpeta.exists()) {
            File[] archivos = carpeta.listFiles();
            if (archivos != null) {
                for (File archivo : archivos) {
                    archivo.delete(); // elimina cada archivo dentro
                }
            }
            carpeta.delete(); // elimina la carpeta vacía
        }
    }

    @Test
    void testIniciar_pedido( ) throws YaHayUnPedidoEnCursoException
    {
    	restaurante_1.iniciarPedido("Daniel", "Bogotá");
    	
    }
    @Test
    void testIniciar_pedido_error( ) throws YaHayUnPedidoEnCursoException
    {
    	restaurante_1.iniciarPedido("Daniel", "Bogotá");
        //Asertar que lanzó el error esperado mediante una función anónima
        YaHayUnPedidoEnCursoException exception = assertThrows(
            YaHayUnPedidoEnCursoException.class,
            () -> restaurante_1.iniciarPedido("Juan", "Bogotá")
        );

        String expectedMessage = "Ya existe un pedido en curso, para el cliente Daniel así que no se puede crear un pedido para Juan";
        assertEquals(expectedMessage, exception.getMessage(), "El mensaje de la excepción no es el esperado.");
    	
    	
    }
    @Test
    void testcerrarYGuardarPedido_error_no_pedido( ) throws NoHayPedidoEnCursoException, IOException
    {
        //Asertar que lanzó el error esperado mediante una función anónima
    	NoHayPedidoEnCursoException exception = assertThrows(
    			NoHayPedidoEnCursoException.class,
                () -> restaurante_1.cerrarYGuardarPedido()
            );
    	 String expectedMessage = "Actualmente no hay un pedido en curso";
         assertEquals(expectedMessage, exception.getMessage(), "El mensaje de la excepción no es el esperado.");
        
    	
    	
    }
    @Test
    void testcerrarYGuardarPedido_no_carpeta( ) throws NoHayPedidoEnCursoException, IOException, YaHayUnPedidoEnCursoException
    {
    	//Vamos a verificar que, en caso que no haya carpeta, el método sea capaz de crearla
    	
    	//1. Eliminar en caso que exista
    	   // 1 Definir el nombre de la carpeta esperada (igual que en la clase)
        String nombreCarpeta = "facturas"; // o el valor real de CARPETA_FACTURAS
        File carpeta = new File(nombreCarpeta);

        // 2️⃣ Eliminar la carpeta si existe (para comenzar limpio)
        if (carpeta.exists()) {
            for (File archivo : carpeta.listFiles()) {
                archivo.delete();
            }
            carpeta.delete();
        }
        
        // 3 crear el pedido
        restaurante_1.iniciarPedido("Daniel", "Bogotá");
        
        //4 correr el método a probar
        restaurante_1.cerrarYGuardarPedido();

        // 5️⃣ Verificar que la carpeta se haya creado
        assertTrue(carpeta.exists(), "La carpeta de facturas debería haberse creado.");
        carpeta.delete();
    	
    	
    }
    @Test
    void testcerrarYGuardarPedido( ) throws NoHayPedidoEnCursoException, IOException, YaHayUnPedidoEnCursoException
    {
    	restaurante_1.iniciarPedido("Daniel", "Bogotá");
    	restaurante_1.cerrarYGuardarPedido(); //hay pedido
    	
    }
    @Test
    void testcerrarYGuardarPedido_nuevo_pedido( ) throws NoHayPedidoEnCursoException, IOException, YaHayUnPedidoEnCursoException
    {
    	restaurante_1.iniciarPedido("Daniel", "Bogotá");
    	restaurante_1.cerrarYGuardarPedido(); //hay pedido, pero ya se va a ir
    	restaurante_1.iniciarPedido("Juan", "Medellín"); //se debería poder crear el pedido, puesto que el anterior ya se guardó
    	
    }
    @Test
    void testGetPedidoEnCurso() throws YaHayUnPedidoEnCursoException
    {
    	//Iniciamos un pedido
    	restaurante_1.iniciarPedido("Daniel", "Bogotá");
    	//Accedemos al pedido en curso
    	Pedido pedido_en_curso = restaurante_1.getPedidoEnCurso();

    	//El pedido en curso no debería ser null
    	assertNotNull(pedido_en_curso, "El pedido en curso no debería ser nulo.");
    	//El nombre del cliente debería ser el mismo que el de iniciar pedido
    	assertEquals("Daniel", pedido_en_curso.getNombreCliente(), "El nombre del cliente no es correcto.");
    	
    }
    @Test
    void testGetPedidos() throws YaHayUnPedidoEnCursoException, NoHayPedidoEnCursoException, IOException
    {
    	restaurante_1.iniciarPedido("Daniel", "Bogotá");
    	restaurante_1.cerrarYGuardarPedido(); //hay pedido, pero ya se va a ir
    	restaurante_1.iniciarPedido("Juan", "Medellín");
    	restaurante_1.cerrarYGuardarPedido();

    	//Obtenemos a los pedidos
    	 ArrayList<Pedido> listado_pedidos = restaurante_1.getPedidos();
    	 
    	 //Comparamos que la información de los pedidos sea correcta
     	assertNotNull(listado_pedidos.get(0), "El pedido en curso no debería ser nulo.");
    	assertEquals("Daniel", listado_pedidos.get(0).getNombreCliente(), "El nombre del cliente no es correcto.");
    	
    	assertNotNull(listado_pedidos.get(1), "El pedido en curso no debería ser nulo.");
    	assertEquals("Juan", listado_pedidos.get(1).getNombreCliente(), "El nombre del cliente no es correcto.");    	 
    	
    }
    //TESTS DE CARGA
    @Test
    void testCcargarInformacionRestaurante() throws IOException, NumberFormatException, HamburguesaException{
    	//Creamos un archivo de ingredientes vacio
    	File archivo_ingredientes = new File("ingredientes.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_ingredientes = new PrintWriter(archivo_ingredientes);
        w_ingredientes.println(ingrediente_1.getNombre() + ";" + ingrediente_1.getCostoAdicional());
        w_ingredientes.println(ingrediente_2.getNombre() + ";" + ingrediente_2.getCostoAdicional());
        w_ingredientes.close(); 
        
        //Creamos un archivo de menu
    	File archivoMenu = new File("menu.txt");
    	
        // Escribir texto en el archivo de productos
        PrintWriter w_menu = new PrintWriter(archivoMenu);
        w_menu.println(producto_menu_1.getNombre()+ ";" + producto_menu_1.getPrecio());
        w_menu.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio());
        w_menu.close(); 
        
        //Creamos un archivo de combos
    	File archivoCombos = new File("combo.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_combo = new PrintWriter(archivoCombos);
        w_combo.println(combo_1.getNombre()+ ";" + (DESCUENTO*100)+"%"+";"+producto_menu_1.getNombre()+";"+producto_menu_2.getNombre()); //espera el descuento del combo
        w_combo.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio());
        w_combo.close(); 
        
        
        //Pasarle el archivo a la funcion de restaurante
        restaurante_1.cargarInformacionRestaurante(archivo_ingredientes, archivoMenu, archivoCombos);
    }
    //Test de carga exitosa
    @Test
    void testGetMenuBase() throws IOException, NumberFormatException, HamburguesaException{
    	//Creamos un archivo de ingredientes vacio
    	File archivo_ingredientes = new File("ingredientes.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_ingredientes = new PrintWriter(archivo_ingredientes);
        w_ingredientes.println(ingrediente_1.getNombre() + ";" + ingrediente_1.getCostoAdicional());
        w_ingredientes.println(ingrediente_2.getNombre() + ";" + ingrediente_2.getCostoAdicional());
        w_ingredientes.close(); 
        
        //Creamos un archivo de menu
    	File archivoMenu = new File("menu.txt");
    	
        // Escribir texto en el archivo de productos
        PrintWriter w_menu = new PrintWriter(archivoMenu);
        w_menu.println(producto_menu_1.getNombre()+ ";" + producto_menu_1.getPrecio());
        w_menu.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio());
        w_menu.close(); 
        
        //Creamos un archivo de combos
    	File archivoCombos = new File("combo.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_combo = new PrintWriter(archivoCombos);
        w_combo.println(combo_1.getNombre()+ ";" + (DESCUENTO*100)+"%"+";"+producto_menu_1.getNombre()+";"+producto_menu_2.getNombre()); //espera el descuento del combo
        w_combo.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio());
        w_combo.close(); 
        
        
        //Pasarle el archivo a la funcion de restaurante
        restaurante_1.cargarInformacionRestaurante(archivo_ingredientes, archivoMenu, archivoCombos);
        
        //DISTINTO: Comparar los menus bases
        ArrayList<ProductoMenu> listado_menus = restaurante_1.getMenuBase();
        
        //Comparar los elementos
        assertNotNull(listado_menus.get(0), "El menu no debería ser nulo.");
    	assertEquals("café", listado_menus.get(0).getNombre(), "El nombre del producto no es correcto.");
    	assertEquals(1000, listado_menus.get(0).getPrecio(), "El precio del producto no es correcto.");
    	
        assertNotNull(listado_menus.get(1), "El menu no debería ser nulo.");
    	assertEquals("pan", listado_menus.get(1).getNombre(), "El nombre del producto no es correcto.");
    	assertEquals(500, listado_menus.get(1).getPrecio(), "El precio del producto no es correcto.");
        
    }
    @Test
    void testGetMenuCombos() throws IOException, NumberFormatException, HamburguesaException{
    	//Creamos un archivo de ingredientes vacio
    	File archivo_ingredientes = new File("ingredientes.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_ingredientes = new PrintWriter(archivo_ingredientes);
        w_ingredientes.println(ingrediente_1.getNombre() + ";" + ingrediente_1.getCostoAdicional());
        w_ingredientes.println(ingrediente_2.getNombre() + ";" + ingrediente_2.getCostoAdicional());
        w_ingredientes.close(); 
        
        //Creamos un archivo de menu
    	File archivoMenu = new File("menu.txt");
    	
        // Escribir texto en el archivo de productos
        PrintWriter w_menu = new PrintWriter(archivoMenu);
        w_menu.println(producto_menu_1.getNombre()+ ";" + producto_menu_1.getPrecio());
        w_menu.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio());
        w_menu.close(); 
        
        //Creamos un archivo de combos
    	File archivoCombos = new File("combo.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_combo = new PrintWriter(archivoCombos);
        w_combo.println(combo_1.getNombre()+ ";" + (DESCUENTO*100)+"%"+";"+producto_menu_1.getNombre()+";"+producto_menu_2.getNombre()); //espera el descuento del combo
        w_combo.close(); 
        
        
        //Pasarle el archivo a la funcion de restaurante
        restaurante_1.cargarInformacionRestaurante(archivo_ingredientes, archivoMenu, archivoCombos);
        
        //DISTINTO: Comparar los menus bases
        ArrayList<Combo> listado_combos = restaurante_1.getMenuCombos();
        
        //Comparar los elementos
        assertNotNull(listado_combos.get(0), "El menu no debería ser nulo.");
    	assertEquals("combo_1", listado_combos.get(0).getNombre(), "El nombre del combo no es correcto.");
    	assertEquals(1125, listado_combos.get(0).getPrecio(), "El precio del combo no es correcto.");
    	
        
    }
    //error al escribir un producto como nulo
    @Test
    void testCargarInformacionRestaurante_error_Combo_ingrediente_nulo() throws IOException, NumberFormatException, HamburguesaException{
        
      //Creamos un archivo de ingredientes vacio
    	File arch_ingre = new File("ingre.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_ingre = new PrintWriter(arch_ingre);
        w_ingre.println(ingrediente_2.getNombre() + ";" + ingrediente_2.getCostoAdicional()); 
        w_ingre.close(); 
        
        //Creamos un archivo de menu
    	File archMenu = new File("men.txt");
    	
        // Escribir texto en el archivo de productos
        PrintWriter w_men = new PrintWriter(archMenu);
        w_men.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio()); 
        w_men.close(); 
        
        //Creamos un archivo de combos
    	File archCombos = new File("comb.txt");
    	
    	//Creamos un nuevo combo con el mismo nombre
    	ArrayList<ProductoMenu> lis = new ArrayList<>();
    	lis.add(producto_menu_2);
    	lis.add(producto_menu_1); //agregamos un producto al combo que no cargamos en la otra función
    	Combo combo_2 = new Combo("combo_1", DESCUENTO, lis); 
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_comb = new PrintWriter(archCombos);
        w_comb.println(combo_2.getNombre()+ ";" + (DESCUENTO*100)+"%"+";"+producto_menu_1.getNombre()+";"+producto_menu_2.getNombre()); //no va a encontrar al producto con ese nombre, pues no se cargó el producto_menu_1
        w_comb.close(); 
        
        //ERROR, INGRESAR OTRO COMBO CON EL MISMO NOMBRE
        //Asertar que lanzó el error esperado mediante una función anónima
        ProductoFaltanteException exception = assertThrows(
        		ProductoFaltanteException.class,
            () -> restaurante_1.cargarInformacionRestaurante(arch_ingre, archMenu, archCombos)
        );

        String expectedMessage = "El producto café no aparece en la información del restaurante";
        assertEquals(expectedMessage, exception.getMessage(), "El mensaje de la excepción no es el esperado.");
    }
    @Test
    void testGetIngredientes() throws IOException, NumberFormatException, HamburguesaException{
    	//Creamos un archivo de ingredientes vacio
    	File archivo_ingredientes = new File("ingredientes.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_ingredientes = new PrintWriter(archivo_ingredientes);
        w_ingredientes.println(ingrediente_1.getNombre() + ";" + ingrediente_1.getCostoAdicional());
        w_ingredientes.println(ingrediente_2.getNombre() + ";" + ingrediente_2.getCostoAdicional());
        w_ingredientes.close(); 
        
        //Creamos un archivo de menu
    	File archivoMenu = new File("menu.txt");
    	
        // Escribir texto en el archivo de productos
        PrintWriter w_menu = new PrintWriter(archivoMenu);
        w_menu.println(producto_menu_1.getNombre()+ ";" + producto_menu_1.getPrecio());
        w_menu.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio());
        w_menu.close(); 
        
        //Creamos un archivo de combos
    	File archivoCombos = new File("combo.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_combo = new PrintWriter(archivoCombos);
        w_combo.println(combo_1.getNombre()+ ";" + (DESCUENTO*100)+"%"+";"+producto_menu_1.getNombre()+";"+producto_menu_2.getNombre()); //espera el descuento del combo
        w_combo.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio());
        w_combo.close(); 
        
        
        //Pasarle el archivo a la funcion de restaurante
        restaurante_1.cargarInformacionRestaurante(archivo_ingredientes, archivoMenu, archivoCombos);
        
        //DISTINTO: Comparar los menus bases
        ArrayList<Ingrediente> listado_ingredientes = restaurante_1.getIngredientes();
        
        //Comparar los elementos
        assertNotNull(listado_ingredientes.get(0), "El menu no debería ser nulo.");
    	assertEquals("suero", listado_ingredientes.get(0).getNombre(), "El nombre del ingrediente no es correcto.");
    	assertEquals(1500, listado_ingredientes.get(0).getCostoAdicional(), "El precio del ingrediente no es correcto.");
    	
        assertNotNull(listado_ingredientes.get(1), "El menu no debería ser nulo.");
    	assertEquals("mantequilla", listado_ingredientes.get(1).getNombre(), "El nombre del ingrediente no es correcto.");
    	assertEquals(1500, listado_ingredientes.get(1).getCostoAdicional(), "El precio del ingrediente no es correcto.");
        
    }
    
    //Agarrar errores al momento de cargar archivos
    
    //Error al cargar el archivo de ingredientes

    @Test
    void testCargarInformacionRestaurante_error_ingredientes() throws IOException, NumberFormatException, HamburguesaException{
    	//Creamos un archivo de ingredientes vacio
    	File archivo_ingredientes = new File("ingredientes.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_ingredientes = new PrintWriter(archivo_ingredientes);
        w_ingredientes.println(ingrediente_1.getNombre() + ";" + ingrediente_1.getCostoAdicional());
        w_ingredientes.println(ingrediente_1.getNombre() + ";" + ingrediente_1.getCostoAdicional()); //Debería provocar un ERROR, hay 2 ingredientes iguales
        w_ingredientes.close(); 
        
        //Creamos un archivo de menu
    	File archivoMenu = new File("menu.txt");
    	
        // Escribir texto en el archivo de productos
        PrintWriter w_menu = new PrintWriter(archivoMenu);
        w_menu.println(producto_menu_1.getNombre()+ ";" + producto_menu_1.getPrecio());
        w_menu.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio());
        w_menu.close(); 
        
        //Creamos un archivo de combos
    	File archivoCombos = new File("combo.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_combo = new PrintWriter(archivoCombos);
        w_combo.println(combo_1.getNombre()+ ";" + (DESCUENTO*100)+"%"+";"+producto_menu_1.getNombre()+";"+producto_menu_2.getNombre()); //espera el descuento del combo
        w_combo.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio());
        w_combo.close(); 
        
        
        //Pasarle el archivo a la funcion de restaurante y atrapar el error de los ingredientes
      //Asertar que lanzó el error esperado mediante una función anónima
        IngredienteRepetidoException exception = assertThrows(
        		IngredienteRepetidoException.class,
            () -> restaurante_1.cargarInformacionRestaurante(archivo_ingredientes, archivoMenu, archivoCombos)
        );

        String expectedMessage = "El ingrediente suero está repetido";
        assertEquals(expectedMessage, exception.getMessage(), "El mensaje de la excepción no es el esperado.");

    }
    
    //Erorr al cargar el archivo de menú
    @Test
    void testCargarInformacionRestaurante_error_Menus() throws IOException, NumberFormatException, HamburguesaException{
    	//Creamos un archivo de ingredientes vacio
    	File archivo_ingredientes = new File("ingredientes.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_ingredientes = new PrintWriter(archivo_ingredientes);
        w_ingredientes.println(ingrediente_1.getNombre() + ";" + ingrediente_1.getCostoAdicional());
        w_ingredientes.println(ingrediente_2.getNombre() + ";" + ingrediente_2.getCostoAdicional()); 
        w_ingredientes.close(); 
        
        //Creamos un archivo de menu
    	File archivoMenu = new File("menu.txt");
    	
        // Escribir texto en el archivo de productos
        PrintWriter w_menu = new PrintWriter(archivoMenu);
        w_menu.println(producto_menu_1.getNombre()+ ";" + producto_menu_1.getPrecio());
        w_menu.println(producto_menu_1.getNombre()+ ";" + producto_menu_1.getPrecio()); //Debería provocar un ERROR, hay 2 ingredientes iguales
        w_menu.close(); 
        
        //Creamos un archivo de combos
    	File archivoCombos = new File("combo.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_combo = new PrintWriter(archivoCombos);
        w_combo.println(combo_1.getNombre()+ ";" + (DESCUENTO*100)+"%"+";"+producto_menu_1.getNombre()+";"+producto_menu_2.getNombre()); //espera el descuento del combo
        w_combo.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio());
        w_combo.close(); 
        
        
        //Pasarle el archivo a la funcion de restaurante y atrapar el error de los menus
      //Asertar que lanzó el error esperado mediante una función anónima
        ProductoRepetidoException exception = assertThrows(
        		ProductoRepetidoException.class,
            () -> restaurante_1.cargarInformacionRestaurante(archivo_ingredientes, archivoMenu, archivoCombos)
        );

        String expectedMessage = "El producto café está repetido";
        assertEquals(expectedMessage, exception.getMessage(), "El mensaje de la excepción no es el esperado.");
 
    }
    
    //Error al cargar el archivo de combos
    @Test
    void testCargarInformacionRestaurante_error_Combos() throws IOException, NumberFormatException, HamburguesaException{
    	//Creamos un archivo de ingredientes vacio
    	File archivo_ingredientes = new File("ingredientes.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_ingredientes = new PrintWriter(archivo_ingredientes);
        w_ingredientes.println(ingrediente_1.getNombre() + ";" + ingrediente_1.getCostoAdicional());
        w_ingredientes.close(); 
        
        //Creamos un archivo de menu
    	File archivoMenu = new File("menu.txt");
    	
        // Escribir texto en el archivo de productos
        PrintWriter w_menu = new PrintWriter(archivoMenu);
        w_menu.println(producto_menu_1.getNombre()+ ";" + producto_menu_1.getPrecio());
        w_menu.close(); 
        
        //Creamos un archivo de combos
    	File archivoCombos = new File("combo.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_combo = new PrintWriter(archivoCombos);
        w_combo.println(combo_1.getNombre()+ ";" + (DESCUENTO*100)+"%"+";"+producto_menu_1.getNombre()); //espera el descuento del combo
        w_combo.close(); 
        
        
        //Cargar los datos una vez
        restaurante_1.cargarInformacionRestaurante(archivo_ingredientes, archivoMenu, archivoCombos);
        
        //Sacar el error al cargar otro combo --------------------
      //Creamos un archivo de ingredientes vacio
    	File arch_ingre = new File("ingre.txt");
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_ingre = new PrintWriter(arch_ingre);
        w_ingre.println(ingrediente_2.getNombre() + ";" + ingrediente_2.getCostoAdicional()); 
        w_ingre.close(); 
        
        //Creamos un archivo de menu
    	File archMenu = new File("men.txt");
    	
        // Escribir texto en el archivo de productos
        PrintWriter w_men = new PrintWriter(archMenu);
        w_men.println(producto_menu_2.getNombre()+ ";" + producto_menu_2.getPrecio()); 
        w_men.close(); 
        
        //Creamos un archivo de combos
    	File archCombos = new File("comb.txt");
    	
    	//Creamos un nuevo combo con el mismo nombre
    	ArrayList<ProductoMenu> lis = new ArrayList<>();
    	lis.add(producto_menu_2);
    	Combo combo_2 = new Combo("combo_1", DESCUENTO, lis); //aqui esta el error
    	
        // Escribir texto en el archivo de ingredientes
        PrintWriter w_comb = new PrintWriter(archCombos);
        w_comb.println(combo_2.getNombre()+ ";" + (DESCUENTO*100)+"%"+";"+producto_menu_2.getNombre()); //espera el descuento del combo
        w_comb.close(); 
        
        //ERROR, INGRESAR OTRO COMBO CON EL MISMO NOMBRE
        //Asertar que lanzó el error esperado mediante una función anónima
        ProductoRepetidoException exception = assertThrows(
        		ProductoRepetidoException.class,
            () -> restaurante_1.cargarInformacionRestaurante(arch_ingre, archMenu, archCombos)
        );

        String expectedMessage = "El producto combo_1 está repetido";
        assertEquals(expectedMessage, exception.getMessage(), "El mensaje de la excepción no es el esperado.");

    }
    
}