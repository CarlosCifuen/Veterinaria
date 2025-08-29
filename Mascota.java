import java.util.ArrayList;

public class Mascota {

//atributos
private String especie;
private String raza;
private int edad;
private String nombre;
private Duenio persona;
private ArrayList<Consulta> consultas;

public Mascota(String nombre, String especie, String raza, int edad, Duenio persona, ArrayList<Consulta> consultas) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.raza = raza;
        this.persona = persona;
        this.consultas = new ArrayList<Consulta>();
    }
    
public String getespecie(){
return especie;
}

public String getnombre(){
return nombre;
}

public String getraza(){
return raza;
}

public int getedad(){
return edad;
}

public Duenio getpersona(){
return persona;
}

public void setpersona(Duenio persona) { this.persona = persona; }

public ArrayList<Consulta> getconsultas(){
    return consultas;
    }    
public void agregarconsulta(Consulta consulta){
    if (consulta == null) return;
    if (consultas == null) consultas = new ArrayList<>(); 
    if (!consultas.contains(consulta)) { 
        consultas.add(consulta);
}  

}
}
