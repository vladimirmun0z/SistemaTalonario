package SistemaTalonario;

import java.util.List;
import SistemaTalonario.Model.Talonario;
import SistemaTalonario.Services.TalonarioServiceImpl;

public class SistemaTalonario {

    public static void main(String[] args) {
        
    	//guardar();
    	modificar();
    }

    private static void guardar() {
        Talonario talonario = new Talonario();
        talonario.setCarnet("MH100224");
        talonario.setDescripcion("Matricula Cuota 1");
        talonario.setFecha("21-03-2026");
        talonario.setEstado("A");

        TalonarioServiceImpl servicio = new TalonarioServiceImpl();
        servicio.guardar(talonario);
    }

    private static void modificar() {
        Talonario talonario = new Talonario();
        talonario.setId(1);
        talonario.setCarnet("MH100224");
        talonario.setDescripcion("Matricula");
        talonario.setFecha("11-03-2026");
        talonario.setEstado("P");

        TalonarioServiceImpl servicio = new TalonarioServiceImpl();
        servicio.modificar(talonario);
    }

    private static void eliminar() {
        Talonario talonario = new Talonario();
        talonario.setId(1);

        TalonarioServiceImpl servicio = new TalonarioServiceImpl();
        servicio.eliminar(talonario);
    }

    private static void listarTodos() {
        TalonarioServiceImpl servicio = new TalonarioServiceImpl();
        List<Talonario> lista = servicio.recuperarTalonarios();

        for (Talonario t : lista) {
            System.out.println(t.getId() + " " + t.getCarnet() + " " + t.getDescripcion() + " " + t.getFecha() + " " + t.getEstado());
        }
    }

    private static void buscarUno() {
        Talonario talonario = new Talonario();
        talonario.setId(1);

        TalonarioServiceImpl servicio = new TalonarioServiceImpl();
        Talonario t = servicio.recuperar(talonario);

        if (t != null) {
            System.out.println(t.getId() + " " + t.getCarnet() + " " + t.getDescripcion() + " " + t.getFecha() + " " + t.getEstado());
        }
    }
}