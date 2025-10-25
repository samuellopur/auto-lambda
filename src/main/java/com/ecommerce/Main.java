package com.ecommerce;

import com.ecommerce.logica.Auto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Auto> listaAutos = Arrays.asList(
                new Auto("Volkswaguen", "Amarok", 25000),
                new Auto("Volkswaguen", "Taos", 32000),
                new Auto("Chevrolet", "Onix", 22000),
                new Auto("Chevrolet", "Traker", 30000),
                new Auto("Fiat", "Cronos", 21000),
                new Auto("Fiat", "Pulse", 24000),
                new Auto("Toyota", "Corolla", 28000),
                new Auto("Toyota", "Yaris", 23000),
                new Auto("Renault", "Stepway", 20000 ),
                new Auto("Renault", "Duster", 27000),
                new Auto("Nissan", "Versa", 25000)
        );

//        1. Ordenar por precio de menor a mayor
        System.out.println("""
                *****************************************
                ++ Lista precio autos de menor a mayor ++
                ***************************************** """);
        List<Auto> ordenPrecio = new ArrayList<Auto>(listaAutos);
        ordenPrecio.sort(Comparator.comparing(Auto::getCosto));
        ordenPrecio.forEach(System.out::println);

//        2. Ordenas por marca y precio usando sorted()
        System.out.println("""
                
                *************************************************
                ++ Lista de autos ordenados por marca y precio ++
                *************************************************""");
        listaAutos.stream()
                .sorted(Comparator
                        .comparing(Auto::getMarca)
                        .thenComparing(Auto::getCosto))
                .forEach(System.out::println);

//        3. Autos con precio inferior a 23000
        System.out.println("""
                
                ************************************************
                ++ Lista de autos con precio inferior a 23000 ++
                ************************************************""");
        listaAutos.stream()
                .filter(auto -> auto.getCosto() <= 23000)
                .forEach(System.out::println);

//        Autos de marca Chevrolet o Volkswaguen
        System.out.println("""
                
                *****************************************************
                ++ Lista de autos de marca Chevrolet y Volswaguen  ++
                *****************************************************""");
        listaAutos.stream()
                .filter(auto -> auto.getMarca().equals("Chevrolet") || auto.getMarca().equals("Volkswaguen"))
                .forEach(System.out::println);

//        Autos cuyo modelo contiene al menos una letra "a"
        System.out.println("""
                
                ************************************************************
                ++ Lista de autos que contienen la letra "a" en su modelo ++
                ************************************************************""");
        listaAutos.stream()
                .filter(auto -> auto.getModelo().toLowerCase().contains("a"))
                .forEach(System.out::println);


    }
}