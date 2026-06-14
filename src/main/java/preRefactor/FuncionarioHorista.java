package preRefactor;
public class FuncionarioHorista {

	private String nome;
	private String matricula;
	private int numHorasDia;
	private int numDias;
	private int valorHora;

	public float calculaValeTransporte(float pQtdeVales) {
		if (pQtdeVales * 1.55 > calcularSalario() * 0.06) {
			return pQtdeVales * (float) 1.55;
		} else {
			return calcularSalario() * (float) 0.06;
		}
	}

	public void setNumHorasDia(int numHorasDia) {
		this.numHorasDia = numHorasDia;
	}

	public void setNumDias(int numDias) {
		this.numDias = numDias;
	}

	public void setValorHora(int valorHora) {
		this.valorHora = valorHora;
	}

	public float calcularSalario() {
		return numHorasDia * numDias * valorHora;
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

	public int getNumHorasDia() {
		return numHorasDia;
	}
}
