package model;

public class Conta {
    private Integer numero;
    private String titular;
    private Double saldoInicial;
    private Double limite;

    public Conta(Integer numero, String titular, Double saldoInicial, Double limite) {
        this.numero = numero;
        this.titular = titular;
        this.saldoInicial = saldoInicial;
        this.limite = limite;
    }

    public Conta() {
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public Double getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(Double saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public Double getLimite() {
        return limite;
    }

    public void setLimite(Double limite) {
        this.limite = limite;
    }

    public void depositar(Double quantia) {
        saldoInicial += quantia;
    }

    public void saque(Double quantia) {
        if (quantia > limite) {
            throw new Exceptions("Valor do saque é superior ao limite");
        } else if (saldoInicial == 0) {
            throw new Exceptions("Sem valor inicial");
        } else if (quantia > saldoInicial) {
            throw new Exceptions("Saldo insuficiente");
        } else {
            saldoInicial -= quantia;
        }
    }

    @Override
    public String toString() {
        return "=== Resumo ===\n"
                + "Número: " + numero
                + ", Titular: " + titular
                + ", Saldo: " + saldoInicial
                + ", Limite: " + limite;
    }

}
