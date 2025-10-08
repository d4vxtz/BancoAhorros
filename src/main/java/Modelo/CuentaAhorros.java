/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author user
 */
public class CuentaAhorros extends CuentaBancaria {

    public CuentaAhorros(String titular, String numeroCuenta, double saldoInicial) {
        super(titular, numeroCuenta, saldoInicial);
    }

    public CuentaAhorros(String titular, String numeroCuenta) {
        super(titular, numeroCuenta);
    }

 
    @Override
    public boolean retirar(double monto) {
        return super.retirar(monto);
    }
}

