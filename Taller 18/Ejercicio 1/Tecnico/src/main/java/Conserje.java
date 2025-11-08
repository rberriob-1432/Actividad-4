public class Conserje implements Limpiador {
    private String nombre;
public Conserje(String nombre){
    this.nombre=nombre;
}
public String getNombre(){
    return nombre;
}
@Override
public void Limpiar(){
    System.out.println("Hola soy "+getNombre()+" y soy conserje y puedo limpiar");
}
    }
