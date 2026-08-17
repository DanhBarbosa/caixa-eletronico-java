package service;

import exception.ContaBloqueadaException;
import exception.ContaInexistenteException;
import exception.SenhaIncorretaException;
import model.ContaBancaria;
import repository.ContaRepository;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AutenticacaoService {

    private static final int LIMITE_TENTATIVAS = 3;

    private final ContaRepository contaRepository;
    private final Map<String, Integer> tentativasFalhas = new HashMap<>();
    private final Set<String> contasBloqueadas = new HashSet<>();

    public AutenticacaoService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    public ContaBancaria autenticar(String numeroConta, String senha)
            throws ContaInexistenteException, SenhaIncorretaException, ContaBloqueadaException {

        ContaBancaria conta = contaRepository.buscarPorNumero(numeroConta);

        if (contasBloqueadas.contains(numeroConta)) {
            throw new ContaBloqueadaException(
                    "Conta bloqueada por excesso de tentativas incorretas. Procure uma agência.");
        }

        if (!conta.verificarSenha(senha)) {
            registrarTentativaFalha(numeroConta);
            int restantes = LIMITE_TENTATIVAS - tentativasFalhas.getOrDefault(numeroConta, 0);

            if (contasBloqueadas.contains(numeroConta)) {
                throw new ContaBloqueadaException(
                        "Senha incorreta. Conta bloqueada após " + LIMITE_TENTATIVAS + " tentativas.");
            }

            throw new SenhaIncorretaException(
                    String.format("Senha incorreta. Tentativas restantes: %d.", restantes));
        }

        tentativasFalhas.remove(numeroConta);
        return conta;
    }

    private void registrarTentativaFalha(String numeroConta) {
        int tentativas = tentativasFalhas.merge(numeroConta, 1, Integer::sum);
        if (tentativas >= LIMITE_TENTATIVAS) {
            contasBloqueadas.add(numeroConta);
        }
    }

    public void desbloquearConta(String numeroConta) {
        contasBloqueadas.remove(numeroConta);
        tentativasFalhas.remove(numeroConta);
    }
}