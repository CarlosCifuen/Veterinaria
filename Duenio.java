import java.util.ArrayList;

public class Duenio {

//atributos
private String telefono;
private ArrayList<Mascota> mascotas;
private String nombre;


public Duenio(String telefono, ArrayList<Mascota> mascotas, String nombre){
    this.telefono = telefono;
    this.mascotas = new ArrayList<Mascota>();
    this.nombre = nombre;

    }
//metodos
public String getnombre(){
    return nombre;
    }

public String gettelefono(){
    return telefono;
    }

public ArrayList<Mascota> getmascotas(){
    return mascotas;
    }    
public void agregarmascota(Mascota mascota) {
        if (mascota != null) mascotas.add(mascota);
}  

public int getnumeromascotas() { return mascotas.size(); }

}