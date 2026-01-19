/*
 * En esta clase personalizamos nuestra propia excepcion
 */
package reto3;

/**
 *
 * @author btrod
 */
public class CorreoErroneo extends Exception {

    public CorreoErroneo() { 

    }

    public CorreoErroneo(String mensaje) {
        super(mensaje);
    }

    public String getMensaje() {
        return super.getMessage();
    }

}

