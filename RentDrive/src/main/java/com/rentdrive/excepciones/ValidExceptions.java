/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rentdrive.excepciones;

/**
 *
 * @author nlc
 */

/**
 * Excepción personalizada para validar datos incorrectos.
 */
public class ValidExceptions extends Exception {
    public ValidExceptions(String mensaje) {
        super(mensaje);
    }
}
