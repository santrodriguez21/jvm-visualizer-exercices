package com.visualizer.domain;

public class Person {
    private final String name;
    private final int id;
    private final byte[] data = new byte[1024]; // 1 KB de datos por objeto

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', id=" + id + "}";
    }
}
