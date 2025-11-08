//Archivo 6
package com.mycompany.operacionbancaria;
public class PagoEnLiena implements Transferencias, pagodeFacturas {
    @Override
    public void Transferencia() {
        System.out.println("Pago de transferencia en linea");
    }
    @Override
    public void pagodeFacturas() {
        System.out.println("Pago de facturas de manera en linea");
    } 
}
