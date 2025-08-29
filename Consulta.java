import java.util.ArrayList;

public class Consulta {

//atributos
private Mascota paciente;
private String fecha;
private String motivo;
private String tratamiento;

public Consulta(Mascota paciente, String fecha, String motivo, String tratamiento) {
    this.paciente = paciente;
    this.fecha = fecha;
    this.motivo = motivo;
    this.tratamiento = tratamiento;
    }

public Mascota getpaciente(){
    return paciente;
    }

public String getfecha(){
    return fecha;
    }    

public String getmotivo(){
    return motivo;
}    

public String gettratamiento(){
    return tratamiento;
    }

}
