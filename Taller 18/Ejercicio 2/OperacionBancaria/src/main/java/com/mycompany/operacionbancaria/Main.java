//Archivo 7
package com.mycompany.operacionbancaria;
public class Main {
    public static void main (String []args){
        CajeroAutomatico c1= new CajeroAutomatico();
        PagoEnLiena p1= new PagoEnLiena();
        c1.Retiros();
        c1.Transferencia();
        p1.Transferencia();
        p1.pagodeFacturas();
    }
}
