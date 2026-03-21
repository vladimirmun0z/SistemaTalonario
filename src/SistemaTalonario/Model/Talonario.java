package SistemaTalonario.Model; 

public class Talonario {
	
    private int id;
    private String carnet;
    private String descripcion;
    private String fecha;
    private String estado; 

    public Talonario() {
    }

    public Talonario(int id, String carnet, String descripcion, String fecha, String estado) {
        this.id = id;
        this.carnet = carnet;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estado = estado;
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}