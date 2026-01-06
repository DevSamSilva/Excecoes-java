package app;

import java.util.InputMismatchException;
import java.util.Scanner;

import model.Conta;

public class app {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("=== Digite os dados ===");
            System.out.println("Número da conta:");
            Integer numero = sc.nextInt();
            sc.nextLine();
            System.out.println("Nome do titular:");
            String titular = sc.nextLine();

            System.out.println("Digite o saldo inicial:");
            Double saldoInicial = sc.nextDouble();
            System.out.println("Digite o limite de saque");
            Double limite = sc.nextDouble();

            Conta conta = new Conta(numero, titular, saldoInicial, limite);

            System.out.println("Digite a quantia do saque: ");
            Double quantia = sc.nextDouble();

            conta.saque(quantia);

            System.out.println(conta);
        } catch (InputMismatchException e) {
            System.out.println("Digite somente números");
        }

        sc.close();
    }
}
