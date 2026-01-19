/*
 * Este programa calcula el mejor mes del año para visitar DisneyLand
 */
package reto2;

import java.util.Arrays;
import java.util.ArrayList;

/**
 *
 * @author btrod
 */
public class Principal {

    public static void main(String[] args) {
        //Creamos los vectores necesarios
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        double[] temperatura = {1.0, 3.2, 6.2, 12.2, 20.1, 19.7, 21.2, 29.3, 20.2, 10.3, 6.3, 2.2};
        double[] lluvia = {10.3, 3.2, 99.0, 97.2, 34.8, 24.8, 5.3, 1.2, 20.3, 28.0, 30.2, 10.3};

        //Revisamos que se han creado correctamente
        System.out.println(Arrays.toString(meses));
        System.out.println(Arrays.toString(temperatura));
        System.out.println(Arrays.toString(lluvia));

        //b) Buscamos el mes mas lluvioso
        double masLluvia = 0.0; //Variable para guardar probabilidad de lluvia mas alta
        String mesLluvia = ""; //Variable para guardar mes correspondiente a la probabilidad
        for (int i = 0; i < lluvia.length; i++) { 

            if (lluvia[i] > masLluvia) {
                masLluvia = lluvia[i];
                mesLluvia = meses[i];
            }

        }
        System.out.println("El mes mas lluvioso es " + mesLluvia + " con una probabilidad del " + masLluvia + " %");

        //c)Media de temperatura del año
        double media = 0.0; //Variable para ir sumando las temperaturas
        for (int i = 0; i < temperatura.length; i++) {
            media += temperatura[i];
        }
        media = Math.round((media/12) * 100.0) / 100.0;
        System.out.println("La temperatura media del 2022 es de: " + media + "ºC");

        /**
         * d) elegimos el que tenga menor probabilidad de lluvia y temperatura
         * agradable
         */
        //Creamos un ArrayList para introducir los indices de los mejores meses ya que no conocemos el tamaño del vector a priori.
        ArrayList<Integer> indiceMejores = new ArrayList<>();
        for (int i = 0; i < temperatura.length; i++) {
            if ((temperatura[i] <= 25.0 && temperatura[i] >= 10.0) && (lluvia[i] <= 25.0)) {
                indiceMejores.add(i);
            }
        }
        System.out.println("Los mejores meses para visitar DisneyLand son:");
        for (int i : indiceMejores) {

            System.out.println(meses[i] + " con una temperatura de " + temperatura[i] + "ºC " + " y una probabilidad de lluvia del " + lluvia[i] + "%");
        }

    }

}
