package com.techlab.articulo.model;

/**
 * CONSIGNA DE ESTA CLASE
 * ------------------------------------------------------------
 * Esta clase debe heredar de Articulo.
 *
 * Representa un artículo alimenticio.
 *
 * ATRIBUTO ESPECÍFICO
 * ------------------------------------------------------------
 * - diasParaVencimiento : int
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
 * - si faltan pocos días para vencer, aplicar descuento
 * - si no, mantener el precio
 */
public class ArticuloAlimenticio extends Articulo {

    private int diasParaVencimiento;

    // TODO:
    // Crear constructor.
    public ArticuloAlimenticio(String nombre, double precio, Categoria categoria, int diasParaVencimiento) {
        super( nombre, precio, categoria);
        this.diasParaVencimiento = diasParaVencimiento;
    }


    public int getDiasParaVencimiento() {
        return diasParaVencimiento;
    }

        public void setDiasParaVencimiento(int diasParaVencimiento) {
        this.diasParaVencimiento = diasParaVencimiento;
    }

    // TODO:
    // Crear getters y setters.

    @Override
    public String getTipoArticulo() {
        // TODO:
        return "alimenticio";
    }

    @Override
    public double calcularPrecioFinal() {
        if (diasParaVencimiento<7) {
            return precio*(1/50);
            
        }
        return precio;
    }

    @Override
    public String getDetalle() {
        
        return "\n dias daltantes para vencimiento: " + getDiasParaVencimiento();
    }


    
}
