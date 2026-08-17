package service;

import exception.CedulasIndisponiveisException;
import exception.SaldoInsuficienteException;
import exception.ValorInvalidoException;
import model.ContaBancaria;
import model.Nota;

import java.util.Map;

public class CaixaEletronicoService {

    private static final double LIMITE_SAQUE_POR_OPERACAO = 2000.0;

    private final DispensadorCedulas dispensadorCedulas;

    public CaixaEletronicoService(DispensadorCedulas dispensadorCedulas) {
        this.dispensadorCedulas = dispensadorCedulas;
    }

    public Map<Nota, Integer> sacar(ContaBancaria conta, double valor)
            throws ValorInvalidoException, SaldoInsuficienteException, CedulasIndisponiveisException {

        validarValorSaque(valor);

        if (conta.getSaldo() < valor) {
            throw new SaldoInsuficienteException("Saldo insuficiente para realizar o saque.");
        }

        Map<Nota, Integer> notas = dispensadorCedulas.calcularDispensa(valor);

        conta.debitar(valor);
        dispensadorCedulas.confirmarDispensa(notas);

        return notas;
    }

    public void depositar(ContaBancaria conta, double valor) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor do depósito deve ser maior que zero.");
        }
        conta.creditar(valor);
    }

    private void validarValorSaque(double valor) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor do saque deve ser maior que zero.");
        }
        if (valor > LIMITE_SAQUE_POR_OPERACAO) {
            throw new ValorInvalidoException(
                    String.format("O valor máximo por saque é R$ %.2f.", LIMITE_SAQUE_POR_OPERACAO));
        }
        int menorCedula = dispensadorCedulas.menorCedulaDisponivel();
        if (menorCedula != Integer.MAX_VALUE && valor % menorCedula != 0) {
            throw new ValorInvalidoException(
                    String.format("O valor do saque deve ser múltiplo de R$ %d.", menorCedula));
        }
    }
}