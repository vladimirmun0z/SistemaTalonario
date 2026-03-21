package SistemaTalonario.Services; 

import java.util.List;

import SistemaTalonario.Model.Talonario; 

public interface ITalonarioService {
    
    public boolean guardar(Talonario talonario);
    
    public Talonario recuperar(Talonario talonario);
    
    public List<Talonario> recuperarTalonarios();
    
    public boolean modificar(Talonario talonario);
    
    public boolean eliminar(Talonario talonario);
}
