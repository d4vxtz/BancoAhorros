/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author user
 */
public class CuentaBancaria {
    private String titular;
    private String numeroCuenta; 
    protected double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public CuentaBancaria(String titular, String numeroCuenta) {
        this(titular, numeroCuenta, 0.0);
    }

    public String datosCuenta() {
        return "Titular: " + titular +
               "\nNúmero de cuenta: " + numeroCuenta +
               "\nSaldo: " + saldo;
    }

    public void reembolsar(double monto) {
        if (monto > 0) {
            saldo += monto;
        }
    }

    public boolean consignar(double monto) {
        if (monto > 0) {
            saldo += monto;
            return true;
        }
        return false;
    }

    public boolean consignar(int monto) {
        return consignar((double) monto);
    }

    public boolean retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            return true;
        }
        return false;
    }

    public boolean retirar(int monto) {
        return retirar((double) monto);
    }

    public double getSaldo() { return saldo; }
    public String getTitular() { return titular; }
    public String getNumeroCuenta() { return numeroCuenta; }
}

