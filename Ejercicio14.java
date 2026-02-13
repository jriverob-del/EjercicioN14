/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio14;

/**
 *
 * @author javie
 */
import java.util.Scanner;
public class Ejercicio14 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int numero = scanner.nextInt();

        int cuadrado = numero * numero;
        int cubo = numero * numero * numero;

        System.out.println("El cuadrado del numero es: " + cuadrado);
        System.out.println("El cubo del numero es: " + cubo);

        scanner.close();
    }
}
