package posRefactor;

import org.junit.jupiter.api.Test;
import preRefactor.FuncionarioMensalista;

import static org.junit.jupiter.api.Assertions.*;

public class FuncionarioMensalistaTest {
    @Test
    public void testCalculaValeTransporteComValesMenorQueSalario() {
        FuncionarioMensalista f1 = new FuncionarioMensalista();

        Integer salary = 1000;
        Integer voucherPackages = 1;
        f1.setValorMes(salary);
        Float result = f1.calculaValeTransporte(voucherPackages);
        assertEquals(result, (float) (salary*0.06));
    }

    @Test
    public void testCalculaValeTransporteComValesMaiorQueSalario() {
        FuncionarioMensalista f1 = new FuncionarioMensalista();

        Integer salary = 1;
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
