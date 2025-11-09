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
/**
 * Clase que representa una motocicleta, hereda de Vehiculo.
 */
public class Motocicleta extends Vehiculo {
    private int cilindrada;

    public Motocicleta() {
        super();
    }

    /**
     * Constructor parametrizado.
     * @param placa Placa de la moto.
     * @param marca Marca de la moto.
     * @param modelo Modelo de la moto.
     * @param precioDia Precio por día.
     * @param cilindrada Cilindrada del motor.
     * @throws ValidExceptions Si algún dato es inválido.
     */
    public Motocicleta(String placa, String marca, String modelo, double precioDia, int cilindrada) throws ValidExceptions {
        super(placa, marca, modelo, precioDia);
        setCilindrada(cilindrada);
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) throws ValidExceptions {
        if (cilindrada <= 0)
            throw new ValidExceptions("La cilindrada debe ser mayor que 0.");
        this.cilindrada = cilindrada;
    }

    @Override
    public String toString() {
        return super.toString() + " [Cilindrada=" + cilindrada + "cc]";
    }
}
