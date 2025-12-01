package ru.vsu.cs.kg2025.group4.boeva_pi.normalcounter;

import java.util.ArrayList;

public class Model {     //вся информация о модели
    public ArrayList<Vector3> vertices;
    public ArrayList<Vector2> textureVertices;
    public ArrayList<Vector3> normals;
    public ArrayList<Polygon> polygons;

    public Model() {
        vertices = new ArrayList<>();
        textureVertices = new ArrayList<>();
        normals = new ArrayList<>();
        polygons = new ArrayList<>();
    }
}