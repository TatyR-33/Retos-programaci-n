/*
 * Esta clase representa un instante de tiempo con una hora y minutos de 24 horas
 */
package reto4;

/**
 *
 * @author btrod
 *
 */
public class Hora {
    //atributos  

    private int hora;
    private int minutos;

    Hora() {
        hora = 0;
        minutos = 0;
    }

    Hora(int hora, int minutos) {
        setHora(hora);
        setMinutos(minutos);
    }

    public void setHora(int hora) {
        if (hora >= 0 && hora < 24) {
            this.hora = hora;
        } else {
            System.out.println("La hora debe estar entre 0 y 24");
        }

    }

    public void setMinutos(int minutos) {
        if (minutos >= 0 && minutos < 60) {
            this.minutos = minutos;
        } else {
            System.out.println("Los minutos deben estar entre 0 y 59");
        }

    }

    public int getHora() {
        return hora;
    }

    public int getMinutos() {
        return minutos;
    }

    public void inc() {
        if (minutos == 59) {
            minutos = 0;
            hora++;
        } else {
            minutos++;
        }
    }

    @Override
    public String toString() {
        return hora + ":" + minutos;
    }

}
