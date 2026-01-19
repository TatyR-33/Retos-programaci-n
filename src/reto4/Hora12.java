/*
 * Esta clase representa un instante de tiempo con una hora y minutos de 12 horas
 */
package reto4;

/**
 *
 * @author btrod
 */
public class Hora12 extends Hora {

    private String momento;

    public String getMomento() {
        return momento;
    }

    public void setMomento(String momento) {
        this.momento = momento;
    }

    @Override
    public void setHora(int hora) {
        if (hora == 0) { //Si es la media noche transformamos el cero en 12 y el momento es am
            super.setHora(12);
            this.momento = "am";
        } else if (hora > 0 && hora < 13) { //Si aun no ha transcurrido el medio dia se asigna el momento am
            super.setHora(hora);
            this.momento = "am";
        } else { //Superado el medio dia restamos 12 horas y se asigna el momento pm
            super.setHora(hora - 12);
            this.momento = "pm";
        }
    }

    @Override
    public void inc() {

        if (super.getMinutos() == 59) {
            super.setMinutos(0);
            if (super.getHora() == 12) {
                super.setHora(1);
                cambioMomento();
            } else {
                super.setHora(super.getHora() + 1);
            }
        } else {
            super.setMinutos(super.getMinutos() + 1);
        }

    }

    private void cambioMomento() { //Metodo interno que cambia el momento del dia entre am y pm, cuando es necesario
        if (momento.equals("am")) {
            momento = "pm";
        } else {
            momento = "am";
        }

    }

    @Override
    public String toString() {
        return super.toString() + momento;
    }

}
