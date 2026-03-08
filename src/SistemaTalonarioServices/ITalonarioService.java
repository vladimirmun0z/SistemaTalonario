package SistemaTalonarioServices; 

import java.util.List;
import SistemaTalonarioModel.Talonario; 

public interface ITalonarioService {
    
    public boolean guardar(Talonario talonario);
    
    public Talonario recuperar(Talonario talonario);
    
    public List<Talonario> recuperarTalonarios();
    
    public Talonario modificar(Talonario talonario);
    
    public boolean eliminar(Talonario talonario);
}
