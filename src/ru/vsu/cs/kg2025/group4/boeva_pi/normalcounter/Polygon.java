package ru.vsu.cs.kg2025.group4.boeva_pi.normalcounter;

import java.util.ArrayList;

public class Polygon {    //все о полигонах
    public ArrayList<Integer> vertexIndices;
    public ArrayList<Integer> textureVertexIndices;
    public ArrayList<Integer> normalIndices;

    public Polygon() {
        vertexIndices = new ArrayList<>();
        textureVertexIndices = new ArrayList<>();
        normalIndices = new ArrayList<>();
    }
}