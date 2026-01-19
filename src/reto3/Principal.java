/*
* Este programa lanza excepciones en caso de que el correo electronico introducido no sea correcto:
*
* Debe de tener el símbolo @
* Que acabe por un dominio válido, en nuestro caso será .com y .es
* El correo electrónico debe empezar siempre por una letra nunca por un número.
 */
package reto3;

import java.util.Scanner;


/**
 *
 * @author btrod
 */
public class Principal {

    public static void main(String[] args) throws CorreoErroneo {
        
        Scanner teclado = new Scanner(System.in);
        //Pedimos el email por pantalla
        System.out.println("Introduzca su correo electrónico: ");
        //Capturamos el email y lo ponemos en minuscula para evitar errores
        String correo = teclado.nextLine().toLowerCase();
        
        //Vamos a comprobar las que el email es correcto y si no se lanzarán mensajes de aviso
        try {
            if (!correo.contains("@")) { //Comprobamos que el correo contiene el @
                throw new CorreoErroneo("El correo electrónico debe contener el símbolo '@'.");
            }

            if (!(correo.endsWith(".com") || correo.endsWith(".es"))) { //comprobamos que termina en .com o .es
                throw new CorreoErroneo("El correo electrónico debe terminar con un dominio válido (.com o .es).");
            }

            char empieza = correo.charAt(0); 
            if (!Character.isLetter(empieza)) {//Comprobamos que el primer caracter del correo es una letra
                throw new CorreoErroneo("El correo electrónico debe comenzar con una letra.");
            }
        } catch (CorreoErroneo e) { //Capturada la excepcion lanza el mensaje de error y ademas informa del motivo.
            System.err.println("Fallo en la entrada de datos");
            System.out.println(e.getMensaje());
        }

    }
}
