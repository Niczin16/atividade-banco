/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projeto.banco;

import java.util.ArrayList;
import java.util.List;

/**
 * Gerencia a colecao de contas do banco.
 *
 * @author Pichau
 */
public class banco {

    private ArrayList<conta> fContas = new ArrayList<>();
    private int proximoNumero = 1;

    // <editor-fold defaultstate="collapsed" desc="abrirConta">
    /**
     * Cria e cadastra uma nova conta. O numero da conta e gerado
     * automaticamente pelo banco, evitando numeros duplicados ou digitados
     * incorretamente por quem chama o metodo.
     */
    public conta abrirConta(String aAgNumero, String aAgNome, Integer aTipo, Double aSaldoInicial) {
        conta novaConta = new conta(aAgNumero, aAgNome, aTipo, proximoNumero, aSaldoInicial);
        fContas.add(novaConta);
        System.out.println("Conta " + novaConta.getNumero() + " aberta com sucesso!");
        proximoNumero++;
        return novaConta;
    }
    // </editor-fold>

    // <editor-fold defaultstate="collapsed" desc="encerrarConta">
    public boolean encerrarConta(Integer aNumeroConta) {
        conta lConta = buscarConta(aNumeroConta);

        if (lConta == null) {
            System.out.println("Conta nao encontrada!");
            return false;
        }
        if (lConta.isEncerrada()) {
            System.out.println("Essa conta ja esta encerrada!");
            return false;
        }
        if (lConta.getSaldo() < 0) {
            System.out.println("Nao e possivel encerrar contas com saldo negativo!");
            return false;
        }

        lConta.setTipo(conta.TIPO_ENCERRADA);
        System.out.println("Conta encerrada com sucesso! Saldo final: R$ " + String.format("%.2f", lConta.getSaldo()));
        return true;
    }
    // </editor-fold>

    // <editor-fold defaultstate="collapsed" desc="consultarSaldo">
    public void consultarSaldo(Integer aNumero) {
        conta lConta = buscarConta(aNumero);

        if (lConta == null) {
            System.out.println("Conta nao encontrada!");
            return;
        }
        if (lConta.isEncerrada()) {
            System.out.println("Nao sera possivel consultar o saldo dessa conta, ela esta encerrada!");
            return;
        }
        System.out.println("O saldo da conta e: R$ " + String.format("%.2f", lConta.getSaldo()));
    }
    // </editor-fold>

    // <editor-fold defaultstate="collapsed" desc="creditar">
    public boolean creditar(Integer aNumero, Double aValor) {
        conta lConta = buscarConta(aNumero);

        if (lConta == null) {
            System.out.println("Conta nao encontrada!");
            return false;
        }
        if (lConta.isEncerrada()) {
            System.out.println("Nao sera possivel creditar nessa conta, ela esta encerrada!");
            return false;
        }
        if (aValor == null || aValor <= 0) {
            System.out.println("Valor invalido para credito!");
            return false;
        }

        lConta.setSaldo(lConta.getSaldo() + aValor);
        System.out.println("Seu saldo agora e de: R$ " + String.format("%.2f", lConta.getSaldo()));
        return true;
    }
    // </editor-fold>

    // <editor-fold defaultstate="collapsed" desc="debitar">
    public boolean debitar(Integer aNumero, Double aValor) {
        conta lConta = buscarConta(aNumero);

        if (lConta == null) {
            System.out.println("Conta nao encontrada!");
            return false;
        }
        if (lConta.isEncerrada()) {
            System.out.println("Nao sera possivel debitar nessa conta, ela esta encerrada!");
            return false;
        }
        if (aValor == null || aValor <= 0) {
            System.out.println("Valor invalido para debito!");
            return false;
        }
        if (lConta.getSaldo() < aValor) {
            System.out.println("Saldo insuficiente para debitar esse valor!");
            return false;
        }

        lConta.setSaldo(lConta.getSaldo() - aValor);
        System.out.println("Seu saldo agora e de: R$ " + String.format("%.2f", lConta.getSaldo()));
        return true;
    }
    // </editor-fold>

    // <editor-fold defaultstate="collapsed" desc="buscarConta">
    /**
     * Ponto unico de busca por numero de conta. Antes, cada metodo repetia
     * o mesmo laco "for" e, pior, comparava o numero da conta com o numero
     * da AGENCIA (getAg_numero), que e uma String, contra um Integer -
     * essa comparacao nunca era verdadeira, entao creditar/debitar/consultar
     * nunca encontravam a conta certa. Aqui a busca e feita corretamente
     * por getNumero().
     */
    public conta buscarConta(Integer aNumero) {
        if (aNumero == null) {
            return null;
        }
        for (conta lConta : fContas) {
            if (lConta.getNumero().equals(aNumero)) {
                return lConta;
            }
        }
        return null;
    }
    // </editor-fold>

    public void listarContas() {
        if (fContas.isEmpty()) {
            System.out.println("Nao ha contas cadastradas!");
            return;
        }
        for (conta lConta : fContas) {
            System.out.println(lConta);
        }
    }

    public boolean isEmpty() {
        return fContas.isEmpty();
    }

    /** Retorna uma copia da lista, para nao permitir alterar fContas por fora do banco. */
    public List<conta> getContas() {
        return new ArrayList<>(fContas);
    }
}
