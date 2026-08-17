import exception.CedulasIndisponiveisException;
import exception.ContaBloqueadaException;
import exception.ContaInexistenteException;
import exception.SaldoInsuficienteException;
import exception.SenhaIncorretaException;
import exception.ValorInvalidoException;
import model.ContaBancaria;
import model.Nota;
import repository.ContaRepository;
import service.AutenticacaoService;
import service.CaixaEletronicoService;
import service.DispensadorCedulas;
import util.InputReader;

import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputReader inputReader = new InputReader(scanner);

        ContaRepository contaRepository = new ContaRepository();
        AutenticacaoService autenticacaoService = new AutenticacaoService(contaRepository);
        DispensadorCedulas dispensadorCedulas = new DispensadorCedulas();
        CaixaEletronicoService caixaService = new CaixaEletronicoService(dispensadorCedulas);

        inicializarDadosDemo(contaRepository, dispensadorCedulas);

        System.out.println("=== CAIXA ELETRÔNICO ===");

        boolean encerrarSistema = false;
        while (!encerrarSistema) {
            System.out.println("\nInsira o cartão (digite o número da conta) ou '0' para desligar o caixa.");
            String numeroConta = inputReader.lerTexto("Número da conta: ");

            if (numeroConta.equals("0")) {
                encerrarSistema = true;
                continue;
            }

            String senha = inputReader.lerTexto("Digite sua senha: ");

            try {
                ContaBancaria conta = autenticacaoService.autenticar(numeroConta, senha);
                iniciarSessao(conta, inputReader, caixaService, autenticacaoService);
            } catch (ContaInexistenteException | SenhaIncorretaException | ContaBloqueadaException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        System.out.println("Caixa eletrônico desligado.");
        scanner.close();
    }

    private static void inicializarDadosDemo(ContaRepository contaRepository, DispensadorCedulas dispensador) {
        contaRepository.salvar(new ContaBancaria("1001", "Maria Silva", "1234", 1500.0));
        contaRepository.salvar(new ContaBancaria("1002", "João Pereira", "5678", 3200.0));

        dispensador.abastecer(Nota.CEM, 20);
        dispensador.abastecer(Nota.CINQUENTA, 20);
        dispensador.abastecer(Nota.VINTE, 30);
        dispensador.abastecer(Nota.DEZ, 40);
        dispensador.abastecer(Nota.CINCO, 40);
    }

    private static void iniciarSessao(ContaBancaria conta, InputReader inputReader,
                                       CaixaEletronicoService caixaService,
                                       AutenticacaoService autenticacaoService) {

        System.out.printf("%nBem-vindo(a), %s!%n", conta.getTitular());
        boolean sessaoAtiva = true;

        while (sessaoAtiva) {
            exibirMenu();
            int opcao = inputReader.lerOpcaoInt("Escolha uma opção: ", 1, 5);

            switch (opcao) {
                case 1:
                    consultarSaldo(conta);
                    break;
                case 2:
                    realizarSaque(conta, inputReader, caixaService);
                    break;
                case 3:
                    realizarDeposito(conta, inputReader, caixaService);
                    break;
                case 4:
                    trocarSenha(conta, inputReader);
                    break;
                case 5:
                    sessaoAtiva = false;
                    System.out.println("Cartão ejetado. Até logo, " + conta.getTitular() + "!");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1 - Consultar saldo");
        System.out.println("2 - Sacar");
        System.out.println("3 - Depositar");
        System.out.println("4 - Trocar senha");
        System.out.println("5 - Sair (ejetar cartão)");
    }

    private static void consultarSaldo(ContaBancaria conta) {
        System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
    }

    private static void realizarSaque(ContaBancaria conta, InputReader inputReader, CaixaEletronicoService caixaService) {
        double valor = inputReader.lerValorDouble("Valor do saque: ");

        try {
            Map<Nota, Integer> notas = caixaService.sacar(conta, valor);
            System.out.println("Saque realizado com sucesso! Retire suas cédulas:");
            notas.forEach((nota, quantidade) ->
                    System.out.printf(" - %d nota(s) de R$ %d%n", quantidade, nota.getValor()));
            System.out.printf("Saldo restante: R$ %.2f%n", conta.getSaldo());
        } catch (ValorInvalidoException | SaldoInsuficienteException | CedulasIndisponiveisException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void realizarDeposito(ContaBancaria conta, InputReader inputReader, CaixaEletronicoService caixaService) {
        double valor = inputReader.lerValorDouble("Valor do depósito: ");

        try {
            caixaService.depositar(conta, valor);
            System.out.printf("Depósito realizado com sucesso! Saldo atual: R$ %.2f%n", conta.getSaldo());
        } catch (ValorInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void trocarSenha(ContaBancaria conta, InputReader inputReader) {
        String senhaAtual = inputReader.lerTexto("Digite a senha atual: ");

        if (!conta.verificarSenha(senhaAtual)) {
            System.out.println("Senha atual incorreta. Operação cancelada.");
            return;
        }

        String novaSenha = inputReader.lerTexto("Digite a nova senha (mínimo 4 dígitos): ");

        try {
            conta.alterarSenha(novaSenha);
            System.out.println("Senha alterada com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}