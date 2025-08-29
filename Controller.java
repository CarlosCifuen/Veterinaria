import java.util.ArrayList;

public class Controller {


    private ArrayList<Duenio> duenios;
    private ArrayList<Mascota> mascotas;
    private ArrayList<Consulta> consultas;

    // constructor
    public Controller() {
        this.duenios = new ArrayList<>();
        this.mascotas = new ArrayList<>();
        this.consultas = new ArrayList<>();
    }


    public void agregarduenio(Duenio duenio) {
        if (duenio == null) return;
        duenios.add(duenio);
    }

    public void agregarmascota(Mascota mascota) {
        if (mascota == null) return;
        mascotas.add(mascota);


        Duenio d = mascota.getpersona();
        if (d != null) d.agregarmascota(mascota);
    }

    public void agregarconsulta(Consulta consulta) {
        if (consulta == null) return;


        if (!consultas.contains(consulta)) consultas.add(consulta);


        Mascota m = consulta.getpaciente();
        if (m != null) {
            ArrayList<Consulta> hist = m.getconsultas();

            if (hist.contains(consulta)) return;

            boolean repetida = false;
            for (Consulta c : hist) {
                if (c.getfecha().equals(consulta.getfecha())
                 && c.getmotivo().equalsIgnoreCase(consulta.getmotivo())) {
                    repetida = true; break;
                }
            }
            if (!repetida) m.agregarconsulta(consulta);
        }
    }


    public ArrayList<Consulta> get_consultas_mascota(Mascota mascota) {
        if (mascota == null) return new ArrayList<>();
        return new ArrayList<>(mascota.getconsultas());
    }


    public Mascota mascota_mas_consultas() {
        if (mascotas.isEmpty()) return null;

        Mascota mejor = null;
        int max = -1;

        for (Mascota m : mascotas) {
            int t = (m.getconsultas() == null) ? 0 : m.getconsultas().size();
            if (t > max) { 
                max = t; 
                mejor = m; 
            }
        }
        return mejor; // null si no hay mascotas
    }
}
