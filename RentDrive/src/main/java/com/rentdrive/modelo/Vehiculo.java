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

public class Vehiculo {
    private String placa;
    private String marca;
    private String modelo;
    private double precioDia;
    private static int contadorVehiculos = 0;

    /**
     * Constructor por defecto.
     */
    public Vehiculo() {
        contadorVehiculos++;
    }

    /**
     * Constructor parametrizado.
     * @param placa Placa del vehículo.
     * @param marca Marca del vehículo.
     * @param modelo Modelo del vehículo.
     * @param precioDia Precio por día de alquiler.
     * @throws ValidExceptions Si algún dato es inválido.
     */
    public Vehiculo(String placa, String marca, String modelo, double precioDia) throws ValidExceptions {
        setPlaca(placa);
        setMarca(marca);
        setModelo(modelo);
        setPrecioDia(precioDia);
        contadorVehiculos++;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) throws ValidExceptions {
        if (placa == null || placa.isEmpty())
            throw new ValidExceptions("La placa no puede estar vacia.");
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) throws ValidExceptions {
        if (marca == null || marca.isEmpty())
            throw new ValidExceptions("La marca no puede estar vacia.");
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) throws ValidExceptions {
        if (modelo == null || modelo.isEmpty())
            throw new ValidExceptions("El modelo no puede estar vacio.");
        this.modelo = modelo;
    }

    public double getPrecioDia() {
        return precioDia;
    }

    public void setPrecioDia(double precioDia) {
        if (precioDia <= 0)
            throw new IllegalArgumentException("El precio por dia debe ser mayor que 0.");
        this.precioDia = precioDia;
    }

    /**
     * @return cantidad total de vehículos creados.
     */
    
    public static int getContadorVehiculos() {
        return contadorVehiculos;
    }

    @Override
    public String toString() {
        return "Vehiculo [Placa = " + placa + ", Marca = " + marca + ", Modelo = " + modelo + ", Precio/Dia = " + precioDia + "]";
    }
}
