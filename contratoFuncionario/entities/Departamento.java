package entities;

public class Departamento {
	private String nomeDepartamento = null;
	
	//////////////////////////////////////////////////////////
	
	public Departamento(String nomeDepartamento) {
		this.nomeDepartamento = nomeDepartamento;
	}

	//////////////////////////////////////////////////////////
	
	public String getNomeDepartamento() {
		return nomeDepartamento;
	}
	public void setNomeDepartamento(String nomeDepartamento) {
		this.nomeDepartamento = nomeDepartamento;
	}
}
