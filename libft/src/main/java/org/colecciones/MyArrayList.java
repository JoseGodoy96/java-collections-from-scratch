package org.colecciones;

public class MyArrayList<E> {

    private Object[] empty = {};

    public MyArrayList() {
        this.empty = new Object[10];
    }

    public MyArrayList(int Capacity) {
        if (Capacity >= 0) {
            this.empty = new Object[Capacity];
        } else {
             throw new IllegalArgumentException("Illegal Capacity");
        }
    }
}
