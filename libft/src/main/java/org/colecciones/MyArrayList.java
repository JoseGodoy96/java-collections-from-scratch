package org.colecciones;

public class MyArrayList<E> {

    private Object[] empty;
    private int total = 0;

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

    public int Size() {
        return total;
    }

    public boolean IsEmpty() {
        if (total == 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean Add(E element) {
        if (total == empty.length) {
            Object[] arr = new Object[empty.length * 2];
            for (int i = 0; i < empty.length; i++) {
                arr[i] = empty[i];
            }
            empty = arr;
        }
        empty[total] = element;
        total++;
        return true;
    }

}
