/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projeto.banco;

import java.util.Scanner;

/**
 *
 * @author Pichau
 */
public class ProjetoBanco {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        banco meuBanco = new banco();
        int op;

        System.out.println("=== Sistema Bancario ===");

        do {
            exibirMenu();
            op = lerInteiro(sc, "Escolha uma opcao: ");

            switch (op) {
                case 0:
                    abrirNovaConta(sc, meuBanco);
                    break;
                case 1:
                    realizarCredito(sc, meuBanco);
                    break;
                case 2:
                    realizarDebito(sc, meuBanco);
                    break;
                case 3:
                    consultarSaldo(sc, meuBanco);
                    break;
                case 4:
                    encerrarConta(sc, meuBanco);
                    break;
                case 5:
                    System.out.println("Encerrando o programa...");
                    break;
                case 6:
                    meuBanco.listarContas();
                    break;
                default:
                    System.out.println("Opcao invalida! Escolha um numero de 0 a 6.");
            }
        } while (op != 5);

        sc.close();
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("0 - Abrir Conta");
        System.out.println("1 - Creditar");
        System.out.println("2 - Debitar");
        System.out.println("3 - Consultar Saldo");
        System.out.println("4 - Encerrar Conta");
        System.out.println("5 - Sair");
        System.out.println("6 - Listar Contas");
    }

    private static void abrirNovaConta(Scanner sc, banco meuBanco) {
        System.out.print("Numero da agencia: ");
        String agNumero = sc.nextLine().trim();

        System.out.print("Nome da agencia: ");
        String agNome = sc.nextLine().trim();

        Integer tipo = lerInteiro(sc, "Tipo da conta (1-Corrente, 2-Poupanca, 3-Investimento): ");
        if (tipo < 1 || tipo > 3) {
            System.out.println("Tipo invalido! Conta nao foi criada.");
            return;
        }

        Double saldoInicial = lerDouble(sc, "Saldo inicial: ");
        if (saldoInicial == null || saldoInicial < 0) {
            System.out.println("Saldo inicial invalido! Conta nao foi criada.");
            return;
        }

        meuBanco.abrirConta(agNumero, agNome, tipo, saldoInicial);
    }

    private static void realizarCredito(Scanner sc, banco meuBanco) {
        if (meuBanco.isEmpty()) {
            System.out.println("Nao ha contas cadastradas!");
            return;
        }
        Integer numero = lerInteiro(sc, "Numero da conta: ");
        Double valor = lerDouble(sc, "Digite o valor para creditar: ");
        if (valor != null) {
            meuBanco.creditar(numero, valor);
        }
    }

    private static void realizarDebito(Scanner sc, banco meuBanco) {
        if (meuBanco.isEmpty()) {
            System.out.println("Nao ha contas cadastradas!");
            return;
        }
        Integer numero = lerInteiro(sc, "Numero da conta: ");
        Double valor = lerDouble(sc, "Digite o valor para debitar: ");
        if (valor != null) {
            meuBanco.debitar(numero, valor);
        }
    }

    private static void consultarSaldo(Scanner sc, banco meuBanco) {
        if (meuBanco.isEmpty()) {
            System.out.println("Nao ha contas cadastradas!");
            return;
        }
        Integer numero = lerInteiro(sc, "Numero da conta: ");
        meuBanco.consultarSaldo(numero);
    }

    private static void encerrarConta(Scanner sc, banco meuBanco) {
        if (meuBanco.isEmpty()) {
            System.out.println("Nao ha contas cadastradas!");
            return;
        }
        Integer numero = lerInteiro(sc, "Numero da conta: ");
        meuBanco.encerrarConta(numero);
    }

    private static int lerInteiro(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = sc.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida! Digite um numero inteiro.");
            }
        }
    }

    private static Double lerDouble(Scanner sc, String mensagem) {
        System.out.print(mensagem);
        String entrada = sc.nextLine().trim();
        try {
            return Double.parseDouble(entrada.replace(",", "."));
        } catch (NumberFormatException e) {
            System.out.println("Valor invalido!");
            return null;
        }
    }
}
