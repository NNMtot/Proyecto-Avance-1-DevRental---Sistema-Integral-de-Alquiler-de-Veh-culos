/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.rentdrive.modelo;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.rentdrive.excepciones.ValidExceptions;

/**
 *
 * @author nlc
 */

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {

            Coche c1 = new Coche("ABC123", "Toyota", "Corolla", 50, 4);
            Coche c2 = new Coche("XYZ789", "Honda" , "Civic", 60, 4);
            Motocicleta m1 = new Motocicleta("MOTO01", "Yamaha", "R3", 40, 300);

            Vehiculo[] vehiculos = {c1, c2, m1};

            System.out.println("=== Lista de Vehiculos Disponibles ===");
            for (Vehiculo v : vehiculos) {
                System.out.println(v);
            }

            System.out.print("\nIngrese la placa del vehiculo a alquilar: ");
            String placa = sc.nextLine();

            Vehiculo seleccionado = null;
            for (Vehiculo v : vehiculos) {
                if (v.getPlaca().equalsIgnoreCase(placa)) {
                    seleccionado = v;
                    break;
                }
            }

            if (seleccionado == null) {
                throw new ValidExceptions("No se encontró un vehiculo con esa placa.");
            }

            System.out.print("Ingrese numero de dias de alquiler: ");
            int dias = sc.nextInt();

            if (dias <= 0) throw new IllegalArgumentException("Los dias deben ser mayores a 0.");

            double total = dias * seleccionado.getPrecioDia();
            System.out.println("\nEl costo total del alquiler es: $" + total);
            System.out.println("Vehículos registrados: " + Vehiculo.getContadorVehiculos());

        } catch (InputMismatchException e) {
            System.err.println("Error: debe ingresar un numero entero para los dias.");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (ValidExceptions e) {
            System.err.println("Error de datos: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
