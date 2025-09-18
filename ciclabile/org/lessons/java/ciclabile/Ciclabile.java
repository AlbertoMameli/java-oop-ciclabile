package ciclabile.org.lessons.java.ciclabile;

public class Ciclabile {
    private int[] numeri;
    private int cont;

    public Ciclabile(int[] numeri) {
        this.numeri = numeri;
        this.cont = 0;
    }

    public int[] getNumeri() {
        return this.numeri;
    }

    public int getCont() {
        return this.cont;
    }

    public boolean hasAncoraElementi() {
        boolean elementi = false;

        if (cont < numeri.length) {
            elementi = true;
        }
        return elementi;
    }

    public int getElementoSuccessivo(){
        int elementoCorrente = this.numeri[cont];
        this.cont++;
        return elementoCorrente;
    }

}
