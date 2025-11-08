package com.mycompany.tecnico;
public class Tecnico implements Reparador {
private String nombre;
public Tecnico(String nombre){
    this.nombre=nombre;
}
public String getNombre(){
    return nombre;
}
@Override
public void Reparar(){
    System.out.println("Hola soy "+getNombre()+" y soy tecnico y puedo reparar");
}
}