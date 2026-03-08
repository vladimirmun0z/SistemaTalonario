package SistemaTalonarioServices; 

import java.util.LinkedList;
import java.util.List;
import SistemaTalonarioModel.Talonario; 
public class TalonarioServiceImpl implements ITalonarioService {
	
	private List<Talonario> talonarios;
	
	public TalonarioServiceImpl() {
		this.talonarios = new LinkedList<>();
	}

	@Override
	public boolean guardar(Talonario talonario) {
		return talonarios.add(talonario);
	}

	@Override
	public Talonario recuperar(Talonario talonario) {
		for (Talonario t : talonarios) {
			if (t.getId() == talonario.getId()) {
				return t;
			}
		}
		return null;
	}
	
	@Override
	public List<Talonario> recuperarTalonarios() {
		return talonarios;
	}

	@Override
	public Talonario modificar(Talonario talonario) {
		for (int i = 0; i < talonarios.size(); i++) {
			if (talonarios.get(i).getId() == talonario.getId()) {
				talonarios.set(i, talonario);
				return talonario;
			}
		}
		return null;
	}

	@Override
	public boolean eliminar(Talonario talonario) {
		return talonarios.removeIf(t -> t.getId() == talonario.getId());
	}
}