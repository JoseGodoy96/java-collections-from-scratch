package org.colecciones;

import java.util.ArrayList;

public class Main {
    static void main() {
        ArrayList<String> languages = new ArrayList<>();
        MyArrayList<String> example = new MyArrayList<>();
        System.out.println("Languaje vacio: " + languages.isEmpty());
        System.out.println(languages.add("hello"));
        System.out.println("Despues de añadir lenguaje: " + languages.isEmpty());
        System.out.println("Example vacio: " + example.IsEmpty());
        System.out.println(example.Add("hello"));
        System.out.println("Despues de añadir example: " + example.IsEmpty());
        //System.out.println(example.Size());
        //languages.add("hello");
        //System.out.println(languages.size());
    }
}
