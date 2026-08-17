package model;

import util.SenhaUtil;

public class ContaBancaria {

    private final String numero;
    private final String titular;
    private double saldo;
    private String senhaHash;

    public ContaBancaria(String numero, String titular, String senha, double saldoInicial) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("Número da conta não pode ser vazio.");
        }
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("Titular não pode ser vazio.");
        }
        if (senha == null || senha.length() < 4) {
            throw new IllegalArgumentException("A senha deve ter pelo menos 4 dígitos.");
        }
        this.numero = numero;
        this.titular = titular;
        this.senhaHash = SenhaUtil.gerarHash(senha);
        this.saldo = saldoInicial;
    }

    public boolean verificarSenha(String senhaDigitada) {
        return this.senhaHash.equals(SenhaUtil.gerarHash(senhaDigitada));
    }

    public void alterarSenha(String novaSenha) {
        if (novaSenha == null || novaSenha.length() < 4) {
            throw new IllegalArgumentException("A nova senha deve ter pelo menos 4 dígitos.");
        }
        this.senhaHash = SenhaUtil.gerarHash(novaSenha);
    }

    public void creditar(double valor) {
        this.saldo += valor;
    }

    public void debitar(double valor) {
        this.saldo -= valor;
    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }
}