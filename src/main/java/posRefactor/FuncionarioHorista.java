package posRefactor;

public class FuncionarioHorista extends Funcionario {
    private int numHorasDia;
    private int numDias;
    private int valorHora;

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
        return (float) numHorasDia * numDias * valorHora;
    }
}
