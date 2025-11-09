
package com.rentdrive.controlador;

import com.rentdrive.modelo.Main;

import java.util.ArrayList;

public class controlador {
    private final ArrayList<Main> listaVehiculos = new ArrayList<>();

    
    public void agregarVehiculo(Main v) {
        listaVehiculos.add(v);
    }

    public ArrayList<Main> getVehiculos() {
        return listaVehiculos;
    }
    
}
