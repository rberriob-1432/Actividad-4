package com.mycompany.almacenamiento;
public interface Almacenamiento {
  public  void guardarArchivo(String nombre, String contenido);
  public void recuperarArchivo(String nombre);
}

