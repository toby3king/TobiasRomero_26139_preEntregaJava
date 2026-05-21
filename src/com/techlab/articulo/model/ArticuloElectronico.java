package com.techlab.articulo.model;

/**
 * CONSIGNA DE ESTA CLASE
 * ------------------------------------------------------------
 * Esta clase debe heredar de Articulo.
 *
 * Representa un artículo electrónico.
 *
 * ATRIBUTO ESPECÍFICO
 * ------------------------------------------------------------
 * - garantiaMeses : int
 *
 * ESTA CLASE DEBE
 * ------------------------------------------------------------
 * - tener constructor
 * - tener getters y setters
 * - sobrescribir getTipoArticulo()
 * - sobrescribir calcularPrecioFinal()
 *
 * IDEA DIDÁCTICA PARA calcularPrecioFinal()
 * ------------------------------------------------------------
 * Podés definir una regla propia, por ejemplo:
 * - si la garantía supera 12 meses, aplicar un recargo
 * - si no, dejar el precio igual
 *
 * Lo importante no es la regla comercial exacta,
 * sino mostrar que cada subtipo implementa el cálculo de manera distinta.
 */
public class ArticuloElectronico extends Articulo {

    private int garantiaMeses;

    // TODO:
    // Crear constructor.
    public ArticuloElectronico( String nombre, double precio, Categoria categoria, int garantiaMeses) {
        // Llamamos al constructor de la superclase para cargar lo común.
        super( nombre, precio, categoria);

        // Cargamos el atributo propio.
        this.garantiaMeses = garantiaMeses;
    }


    // TODO:
    // Crear getters y setters.
    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }
    @Override
    public String getTipoArticulo() {
        // TODO:
        return "Electrico";
    }

    @Override
    public double calcularPrecioFinal() {
        // TODO:
        if (garantiaMeses>12) {
            return precio*((garantiaMeses-12)/100);
            
        }
        return precio;
    }

    @Override
    public String getDetalle() {
        // TODO Auto-generated method stub
        return "\n meses de garantia "+ getGarantiaMeses();
    }

}
