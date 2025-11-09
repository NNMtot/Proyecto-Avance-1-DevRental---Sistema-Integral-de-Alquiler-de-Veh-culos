/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rentdrive.modelo;
import com.rentdrive.excepciones.ValidExceptions;

/**
 *
 * @author nlc
 */


public final class Coche extends Vehiculo {
    private int numPuertas;

    public Coche() {
        super();
    }

    /**
     * Constructor parametrizado de Coche.
     * @param placa Placa del coche.
     * @param marca Marca del coche.
     * @param modelo Modelo del coche.
     * @param precioDia Precio por día.
     * @throws ValidExceptions Si algun dato es invalido.
     * 
     */
    public Coche(String placa, String marca, String modelo, double precioDia, int numPuertas) throws ValidExceptions {
        super(placa, marca, modelo, precioDia);
        setNumPuertas(numPuertas);
    }

    public int getNumPuertas() {
        return numPuertas;
    }

    public void setNumPuertas(int numPuertas) throws ValidExceptions {
        if (numPuertas <= 0)
            throw new ValidExceptions("El número de puertas debe ser mayor que 0.");
        this.numPuertas = numPuertas;
    }

    @Override
    public String toString() {
        return super.toString() + " [Puertas=" + numPuertas + "]";
    }
}
