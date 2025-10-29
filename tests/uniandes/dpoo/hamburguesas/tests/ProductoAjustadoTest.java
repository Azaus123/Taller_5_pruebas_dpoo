package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;


public class ProductoAjustadoTest
{
    private ProductoAjustado producto_ajustado_1;
    private ProductoMenu producto_menu_1;
    private Ingrediente ingrediente_1;
    private Ingrediente ingrediente_2;

    @BeforeEach
    void setUp( ) throws Exception
    {
    	producto_menu_1 = new ProductoMenu( "café", 1000 );
    	producto_ajustado_1 = new ProductoAjustado(producto_menu_1);
    	ingrediente_1 = new Ingrediente("suero", 1500);
    	ingrediente_2 = new Ingrediente("azucar", 500);
    }

    @AfterEach
    void tearDown( ) throws Exception
    {
    }

    @Test
    void testGetNombre( )
    {
        assertEquals( "café", producto_ajustado_1.getNombre( ), "El nombre del producto base no es el esperado." );
    }
    

    @Test
    void testGetPrecio( )
    {
        assertEquals( 1000, producto_ajustado_1.getPrecio( ), "El precio del producto base no es el esperado." );
    }

    @Test
    void testGetPrecio_con_ingrediente()
    {
    	producto_ajustado_1.agregarIngrediente(ingrediente_1);
        assertEquals( 2500, producto_ajustado_1.getPrecio( ), "El precio del producto base con ingrediente no es el esperado." );
    }
    @Test
    void testGetPrecio_con_sin_ingredientes()
    {
    	producto_ajustado_1.agregarIngrediente(ingrediente_1);
    	producto_ajustado_1.eliminarIngrediente(ingrediente_1);
        assertEquals( 1000, producto_ajustado_1.getPrecio( ), "El precio del producto base con ingrediente no es el esperado." );
    }
    
    @Test
    void testgenerarTextoFactura( )
    {
        assertEquals( "café 1000            1000\n", producto_ajustado_1.generarTextoFactura( ), "La factura del producto menú no es la esperada." );
    }
    @Test
    void testgenerarTextoFactura_con_ingredientes( )
    {
    	producto_ajustado_1.agregarIngrediente(ingrediente_1);
    	producto_ajustado_1.agregarIngrediente(ingrediente_2);
    	producto_ajustado_1.eliminarIngrediente(ingrediente_1); //toca quitarle el suero al café
        assertEquals( "café 1000    +azucar                500    -suero            1500\n", producto_ajustado_1.generarTextoFactura( ), "La factura del producto menú no es la esperada." );
    }

}
