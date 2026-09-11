/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projeto.banco;

/**
 * Representa uma conta bancaria.
 *
 * @author Pichau
 */
public class conta {

    // Constantes para o tipo de conta, evitando "numeros magicos" espalhados pelo codigo
    public static final int TIPO_CORRENTE = 1;
    public static final int TIPO_POUPANCA = 2;
    public static final int TIPO_INVESTIMENTO = 3;
    public static final int TIPO_ENCERRADA = 4;

    private String ag_numero;
    private String ag_nome;
    private Integer tipo;
    private Integer numero;
    private Double saldo;

    public conta(String ag_numero, String ag_nome, Integer tipo, Integer numero, Double saldo) {
        this.ag_numero = ag_numero;
        this.ag_nome = ag_nome;
        this.tipo = tipo;
        this.numero = numero;
        this.saldo = (saldo != null) ? saldo : 0.0;
    }

    /**
     * Facilita a checagem de conta encerrada em vez de comparar "tipo == 4"
     * repetidamente pelo codigo todo.
     */
    public boolean isEncerrada() {
        return tipo != null && tipo == TIPO_ENCERRADA;
    }

    public String getAg_numero() {
        return ag_numero;
    }

    public void setAg_numero(String ag_numero) {
        this.ag_numero = ag_numero;
    }

    public String getAg_nome() {
        return ag_nome;
    }

    public void setAg_nome(String ag_nome) {
        this.ag_nome = ag_nome;
    }

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return String.format(
            "Conta %d | Agencia %s - %s | Tipo: %d | Saldo: R$ %.2f",
            numero, ag_numero, ag_nome, tipo, saldo
        );
    }
}
