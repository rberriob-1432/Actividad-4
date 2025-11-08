//Archivo 5
package com.mycompany.operacionbancaria;
public class CajeroAutomatico implements Transferencias, Retiros{
    @Override
    public void Transferencia(){
        System.out.println("Proceso de transferencia banacaria");
    }
    @Override
    public void Retiros(){
        System.out.println("Proceso de retiros");
    }
}
