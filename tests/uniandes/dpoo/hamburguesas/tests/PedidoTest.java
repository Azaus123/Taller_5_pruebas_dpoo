package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*; 
//Agregamos esto para los archivos
import java.io.*;
import java.nio.file.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;



public class PedidoTest
{
    private Pedido pedido_1;
    private Pedido pedido_2;
    private ProductoMenu producto_menu_1;
    private ProductoMenu producto_menu_2;

    @BeforeEach
    void setUp( ) throws Exception
    {
    	//Creamos al combo asociado con un producto
    	producto_menu_1 = new ProductoMenu( "café", 1000 );
    	producto_menu_2 = new ProductoMenu( "pan", 500 );
    	
    	//Creamos un pedido
    	pedido_1 = new Pedido( "Adam", "Bogotá");
    	
    	//Creamos otro pedido
    	pedido_2 = new Pedido( "Joseph", "Medellín");
    	
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    @Test
    void testGetIdPedido( )
    {
    	//TODO: ¿Cómo se crean los IDS?
    	//Como estamos usando una variable estáica para el número de pedidos,
    	//En cada ejecución del test se irá aumentando, por lo que prbar el ID no tiene sentido
    	//Mejor probar que el id asignado del 2 sea mayor que el id asignado del pedido 1
    	assertTrue(pedido_2.getIdPedido() > pedido_1.getIdPedido());
    }
    	
    @Test
    void testGetNombreCliente( )
    {
        assertEquals( "Joseph", pedido_2.getNombreCliente( ), "El cliente del pediddo no es el esperado." );
    }

    @Test
    void testAgregarProducto( )
    {
    	//Aqui se prueban 4 cosas: agregarproducto y getPrecioTotalPedido
    	//Este último, tiene otros 2:getPrecioNetoPedido y getPrecioIVAPedido
    	//Aunque como estos dos últimos son private, no podemos crearles test individuales
    	//Además, como los pedidos son privados, tampoco podemos comparar por tamaño las listas o algo parecido
    	pedido_1.agregarProducto(producto_menu_1);
        assertEquals((1000+190), pedido_1.getPrecioTotalPedido(), "El producto asociado al pedido no se añadió correctamente." );
    }
    
    @Test
    void testgenerarTextoFactura( )
    {
    	pedido_2.agregarProducto(producto_menu_2);
        assertEquals("Cliente: Joseph\nDirección: Medellín\n----------------\npan\n            500\n----------------\nPrecio Neto:  500\nIVA:          95\nPrecio Total: 595\n", pedido_2.generarTextoFactura( ), "La factura del pedido no es la esperada." );
    }
    @Test
    public void testGuardarFactura() throws IOException {
        Path tempFile = null;
        File archivo = null;
        String contenido = null;

        //Crear archivo temporal
        tempFile = Files.createTempFile("factura_test", ".txt");
        archivo = tempFile.toFile();
        
        //Añadir el producto
        pedido_1.agregarProducto(producto_menu_1);

        //Guardar factura
        pedido_1.guardarFactura(archivo);

        //Leer contenido
        contenido = Files.readString(tempFile);

        //Verificar
        assertTrue(contenido.contains("café"));
        assertTrue(contenido.contains("1000"));

    }
    @Test
    public void testGuardarFactura_error_ruta() {
    	//Añadir el producto
        pedido_1.agregarProducto(producto_menu_1);
        
        //Crear una ruta invalida de archivo
        File archivoInvalido = new File("/ruta/invalida/factura.txt");

        //Asertar que lanzó el error esperado mediante una función anónima
        
        assertThrows(FileNotFoundException.class, () -> {
            pedido_1.guardarFactura(archivoInvalido);
        });
    	
    }
    @Test
    public void testGuardarFactura_error_archivo() {
    	//Añadir el producto
        pedido_1.agregarProducto(producto_menu_1);
        
        //Crear una ruta invalida de archivo
        File archivoInvalido = null;

        //Asertar que lanzó el error esperado mediante una función anónima
        assertThrows(FileNotFoundException.class, () -> {
            pedido_1.guardarFactura(archivoInvalido);
        });
    	
    }


}
