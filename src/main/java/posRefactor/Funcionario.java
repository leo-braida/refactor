package posRefactor;

public abstract class Funcionario {

	private String nome;
	private String matricula;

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

	public Float calculaValeTransporte(Float voucherPackages) {
		if (voucherPackages * 1.55 > calcularSalario() * 0.06) {
			return voucherPackages * (float) 1.55;
		} else {
			return calcularSalario() * (float) 0.06;
		}
	}

	abstract float calcularSalario();
}