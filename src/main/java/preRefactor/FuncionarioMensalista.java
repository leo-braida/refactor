package preRefactor;

public class FuncionarioMensalista {

	private String nome;
	private String matricula;
	private int valorMes;

	public float calculaValeTransporte(float pQtdeVales) {
		if (pQtdeVales * 1.55 > calcularSalario() * 0.06) {
			return pQtdeVales * (float) 1.55;
		} else {
			return calcularSalario() * (float) 0.06;
		}
	}

	public void setValorMes(int valorMes) {
		this.valorMes = valorMes;
	}

	public float calcularSalario() {
		return valorMes;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
}
