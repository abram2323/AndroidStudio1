package com.example.milistview;

public class Encapsulador {
    private final int idImagen;
    private final String textoTitulo;
    private final String textoContenido;
    private boolean seleccionado;

    public Encapsulador(int idImagen, String textoTitulo, String textoContenido, boolean seleccionado) {
        this.idImagen = idImagen;
        this.textoTitulo = textoTitulo;
        this.textoContenido = textoContenido;
        this.seleccionado = seleccionado;
    }

    public int get_idImagen() { return idImagen; }
    public String get_textoTitulo() { return textoTitulo; }
    public String get_textoContenido() { return textoContenido; }
    public boolean get_checkBox1() { return seleccionado; }
    public void set_checkBox1(boolean v) { this.seleccionado = v; }
}