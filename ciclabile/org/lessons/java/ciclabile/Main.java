package ciclabile.org.lessons.java.ciclabile;

public class Main {
    public static void main(String[] args) {
        int []n = {12,14,15};
        Ciclabile el = new Ciclabile(n);
        while (el.hasAncoraElementi()) {
            int num = el.getElementoSuccessivo();
            System.out.println(num);
            
        }
    }
}
