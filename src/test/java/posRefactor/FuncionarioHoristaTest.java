package posRefactor;

import org.junit.jupiter.api.Test;
import preRefactor.FuncionarioHorista;
import preRefactor.FuncionarioMensalista;

import static org.junit.jupiter.api.Assertions.*;

public class FuncionarioHoristaTest {
    @Test
    public void testCalculaValeTransporteComValesMenorQueSalario() {
        FuncionarioHorista f1 = new FuncionarioHorista();

        Integer numDays = 1;
        Integer numHours = 1;
        Integer hourlyValue = 1000;
        Integer salary = numDays * numHours * hourlyValue;

        Integer voucherPackages = 1;

        f1.setNumDias(numDays);
        f1.setNumHorasDia(numHours);
        f1.setValorHora(hourlyValue);

        Float result = f1.calculaValeTransporte(voucherPackages);
        assertEquals(result, (float) (salary*0.06));
    }

    @Test
    public void testCalculaValeTransporteComValesMaiorQueSalario() {
        FuncionarioMensalista f1 = new FuncionarioMensalista();

        Integer numDays = 1;
        Integer numHours = 1;
        Integer hourlyValue = 1;
        Integer salary = numDays * numHours * hourlyValue;

        Integer voucherPackages = 1000;

        f1.setValorMes(salary);
        Float result = f1.calculaValeTransporte(voucherPackages);
        assertEquals(result, (float) (voucherPackages*1.55));
    }

    @Test
    public void testCalculaValeTransporteNull() {
        FuncionarioMensalista f1 = new FuncionarioMensalista();

        Integer voucherPackages = null;
        assertThrows(NullPointerException.class, () -> {
            f1.calculaValeTransporte(voucherPackages);
        });
    }

    @Test
    public void testGetAndSetName() {
        FuncionarioMensalista f1 = new FuncionarioMensalista();
        assertNull(f1.getNome());

        String nome = "Leo";
        f1.setNome(nome);
        assertEquals(nome, f1.getNome());
    }

    @Test
    public void testGetAndSetMatricula() {
        FuncionarioMensalista f1 = new FuncionarioMensalista();
        assertNull(f1.getMatricula());

        String matricula = "Leo";
        f1.setMatricula(matricula);
        assertEquals(matricula, f1.getMatricula());
    }
}