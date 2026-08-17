package repository;

import exception.ContaInexistenteException;
import model.ContaBancaria;

import java.util.LinkedHashMap;
import java.util.Map;

public class ContaRepository {

    private final Map<String, ContaBancaria> contas = new LinkedHashMap<>();

    public void salvar(ContaBancaria conta) {
        contas.put(conta.getNumero(), conta);
    }

    public ContaBancaria buscarPorNumero(String numero) throws ContaInexistenteException {
        ContaBancaria conta = contas.get(numero);
        if (conta == null) {
            throw new ContaInexistenteException("Conta não encontrada: " + numero);
        }
        return conta;
    }
}