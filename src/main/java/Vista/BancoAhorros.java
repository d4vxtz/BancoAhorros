/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;

/**
 *
 * @author user
 */
import Modelo.CuentaBancaria;
import Modelo.CuentaAhorros;

public class BancoAhorros {
    public static void main(String[] args) {

        CuentaBancaria cuenta = new CuentaAhorros("Ana Pérez", "000123-01", 100000);

        System.out.println("=== DATOS DE LA CUENTA ===");
        System.out.println(cuenta.datosCuenta());

        cuenta.reembolsar(15000);
        System.out.println("\nReembolso aplicado: 15000");
        System.out.println("Saldo: " + cuenta.getSaldo());

        boolean okConsignacion = cuenta.consignar(50000);
        System.out.println("\nConsignación 50000 ¿exitosa? " + okConsignacion);
        System.out.println("Saldo: " + cuenta.getSaldo());

        boolean okRetiro = cuenta.retirar(120000);
        System.out.println("\nRetiro 120000 ¿exitoso? " + okRetiro);
        System.out.println("Saldo: " + cuenta.getSaldo());
    }
}
