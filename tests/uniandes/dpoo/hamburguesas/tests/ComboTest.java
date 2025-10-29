package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;


public class ComboTest
{
    private Combo combo_1;
    private ProductoMenu producto_menu_1;
    private ProductoMenu producto_menu_2;

    @BeforeEach
    void setUp( ) throws Exception
    {
    	producto_menu_1 = new ProductoMenu( "café", 1000 );
    	producto_menu_2 = new ProductoMenu( "pan", 500 );
    	ArrayList<ProductoMenu> lista = new ArrayList<>();
    	lista.add(producto_menu_1);
    	lista.add(producto_menu_2);
    	
    	combo_1 = new Combo("combo", 0.25, lista);
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    @Test
    void testGetNombre( )
    {
        assertEquals( "combo", combo_1.getNombre( ), "El nombre del combo no es el esperado." );
    }

    @Test
    void testGetPrecio( )
    {
        assertEquals( 1125, combo_1.getPrecio( ), "El precio del combo no es el esperado." );
    }
    
    @Test
    void testgenerarTextoFactura( )
    {
        assertEquals("Combo combo\n Descuento: 0.25\n            1125\n", combo_1.generarTextoFactura( ), "La factura del producto menú no es la esperada." );
    }

}
