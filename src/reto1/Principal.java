/*
 * Este programa transforma numero Hexadecimales en decimales
 */
package reto1;

import java.util.Scanner;
import java.util.Arrays;

/**
 *
 * @author btrod
 */
public class Principal {

    public static void main(String[] args) {
        //Pedir numero hexadecimal de 4 digitos
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca un número hexadecimal de 4 digitos");
        String digitoH = teclado.nextLine().toUpperCase(); //Metemos el hexadecimal en un String por tener letras y numeros.

        while (digitoH.length() != 4) { //comprobamos que el numero introducido tenga 4 digitos
            System.out.println("Por favor introduzca un número hexadecimal de 4 digitos");
            digitoH = teclado.nextLine().toUpperCase();
        }
        
        //Transformar el String en un vector usando el metodo CharAt
        char[] vectorHex = new char[4];//vector con digitos hexadecimales
        int[] vectorDec = new int[4];//vector con digitos decimales
        
        for (int i = 0; i < vectorHex.length; i++) { //Transformamos los digitos introducidos en un vector
            vectorHex[i] = digitoH.charAt(i);
        }
        System.out.println(Arrays.toString(vectorHex));
        

        //Transformar los digitos a su equivalente decimal en otro vector de int
        for (int i = 0; i < 4; i++) {
            //Recogemos el digito equivalente y lo metemos en el vector decimal
            switch (vectorHex[i]) {
                case '0' ->
                    vectorDec[i] = 0;
                case '1' ->
                    vectorDec[i] = 1;
                case '2' ->
                    vectorDec[i] = 2;
                case '3' ->
                    vectorDec[i] = 3;
                case '4' ->
                    vectorDec[i] = 4;
                case '5' ->
                    vectorDec[i] = 5;
                case '6' ->
                    vectorDec[i] = 6;
                case '7' ->
                    vectorDec[i] = 7;
                case '8' ->
                    vectorDec[i] = 8;
                case '9' ->
                    vectorDec[i] = 9;
                case 'A' ->
                    vectorDec[i] = 10;
                case 'B' ->
                    vectorDec[i] = 11;
                case 'C' ->
                    vectorDec[i] = 12;
                case 'D' ->
                    vectorDec[i] = 13;
                case 'E' ->
                    vectorDec[i] = 14;
                case 'F' ->
                    vectorDec[i] = 15;
            }
        }
        System.out.println(Arrays.toString(vectorDec));
        
        double resultado = 0; //Recoge el resultado decimal
        //Transformamos el vector decimal en el resultado
        int potencia = vectorDec.length - 1; //Variable para calcular la potencia que es inversa a las posiciones del vector
        for (int i = 0; i < 4; i++) {

            resultado += vectorDec[i] * Math.pow(16, potencia); //Calculamos la potencia
            potencia--;//Vamos decreciendo la potencia
        }
        System.out.println(resultado);
    }

}
