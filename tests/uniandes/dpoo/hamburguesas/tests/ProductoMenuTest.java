package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest
{
    private ProductoMenu producto_menu_1;

    @BeforeEach
    void setUp( ) throws Exception
    {
    	producto_menu_1 = new ProductoMenu( "café", 1000 );
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    @Test
    void testGetNombre( )
    {
        assertEquals( "café", producto_menu_1.getNombre( ), "El nombre del producto menú no es el esperado." );
    }

    @Test
    void testGetPrecio( )
    {
        assertEquals( 1000, producto_menu_1.getPrecio( ), "El precio del producto menú no es el esperado." );
    }
    
    @Test
    void testgenerarTextoFactura( )
    {
        assertEquals( "café\n            1000\n", producto_menu_1.generarTextoFactura( ), "La factura del producto menú no es la esperada." );
    }

}