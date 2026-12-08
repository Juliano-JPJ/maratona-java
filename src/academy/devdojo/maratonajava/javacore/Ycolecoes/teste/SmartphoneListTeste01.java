package academy.devdojo.maratonajava.javacore.Ycolecoes.teste;

import academy.devdojo.maratonajava.javacore.Ycolecoes.dominio.Smartphone;

import java.util.ArrayList;
import java.util.List;

public class SmartphoneListTeste01 {
    public static void main(String[] args) {
        Smartphone s1 = new Smartphone("1ABC1", "iPhone");
        Smartphone s2 = new Smartphone("2DEF2", "Pixel");
        Smartphone s3 = new Smartphone("2BXD3", "Samsung");
        List<Smartphone> smartphones = new ArrayList<>(6);
        smartphones.add(s1);
        smartphones.add(s2);
        smartphones.add(0, s3);

        for (Smartphone smartphone : smartphones) {
            System.out.println(smartphone);
        }

        Smartphone s4 = new Smartphone("2DEF2", "Pixel");
        Smartphone s5 = new Smartphone("2DEF3", "Pixel");

        System.out.println(smartphones.contains(s4));
        System.out.println(smartphones.contains(s5));
        int indexSmartphone4 = smartphones.indexOf(s4);
        int indexSmartphone5 = smartphones.indexOf(s5);
        System.out.println(indexSmartphone4);
        System.out.println(smartphones.get(indexSmartphone4));
        System.out.println(indexSmartphone5);
    }
}
