package com.techlab.articulo.model;

import com.techlab.articulo.interfaces.Identificable;

/**
 * CONSIGNA DE ESTA CLASE
 * ------------------------------------------------------------
 * Esta clase representa una categoría del sistema.
 *
 * Se utilizará como atributo dentro de Articulo.
 *
 * ATRIBUTOS OBLIGATORIOS
 * ------------------------------------------------------------
 * - codigo : int
 * - nombre : String
 * - descripcion : String
 *
 * ESTA CLASE DEBE
 * ------------------------------------------------------------
 * - implementar Identificable
 * - tener constructor
 * - tener getters y setters
 * - tener toString()
 *
 * IMPORTANTE
 * ------------------------------------------------------------
 * Luego esta clase tendrá su propio CRUD desde MenuCategorias.
 */
public class Categoria implements Identificable {
    static int ID_CATEGORIA=0;
    private int codigo;
    private String nombre;
    private String descripcion;

    // TODO:
    // Crear constructor.
    public Categoria(){

        codigo=setCodigo();
    }

    public Categoria(String nombre){

        codigo=setCodigo();
        this.nombre=nombre;
    }

    public Categoria(String nombre,String descripcion){

        codigo=setCodigo();
        this.nombre=nombre;
        this.descripcion=descripcion;
    }

    private int setCodigo(){
        int aux=ID_CATEGORIA;

        ID_CATEGORIA++;

        return aux;
    }

    @Override
    public int getCodigo() {
        // TODO:
        return this.codigo;
    }

    // TODO:
    // Crear getters y setters restantes.
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        // TODO:
        return this.nombre;
    }
}
