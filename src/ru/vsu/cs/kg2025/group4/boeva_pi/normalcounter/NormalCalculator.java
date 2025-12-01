package ru.vsu.cs.kg2025.group4.boeva_pi.normalcounter;

import java.util.ArrayList;

public class NormalCalculator {

    public static void calculateNormals(Model model) {

        ArrayList<Vector3> vertexNormals = new ArrayList<>();   //всем вершинам присвоили координаты 0
        for (int i = 0; i < model.vertices.size(); i++) {
            vertexNormals.add(new Vector3(0, 0, 0));
        }

        for (Polygon polygon : model.polygons) {   //ищем полигоны  с 3 вершинами
            if (polygon.vertexIndices.size() < 3) continue;

            Vector3 v1 = model.vertices.get(polygon.vertexIndices.get(0));   //приписываем нужные координаты
            Vector3 v2 = model.vertices.get(polygon.vertexIndices.get(1));
            Vector3 v3 = model.vertices.get(polygon.vertexIndices.get(2));

            Vector3 edge1 = new Vector3(v2.x - v1.x, v2.y - v1.y, v2.z - v1.z); //вычислили 2 вектора
            Vector3 edge2 = new Vector3(v3.x - v1.x, v3.y - v1.y, v3.z - v1.z);

            Vector3 faceNormal = Vector3.cross(edge1, edge2);  //есть нормаль треуг, перпенд к плосколсти
            faceNormal.normalize();

            for (Integer vertexIndex : polygon.vertexIndices) {   //по вершинам
                Vector3 currentNormal = vertexNormals.get(vertexIndex);
                vertexNormals.set(vertexIndex, Vector3.add(currentNormal, faceNormal)); //0+текущая
            }
        }

        for (Vector3 normal : vertexNormals) {   //нормализуем=приводим к 1 (удобнее рассчеты делать)
            normal.normalize();
        }

        model.normals = vertexNormals;

        updatePolygonNormals(model); //у полигона и нормали один индекс
    }

    private static void updatePolygonNormals(Model model) {
        for (Polygon polygon : model.polygons) {
            polygon.normalIndices.clear();

            for (Integer vertexIndex : polygon.vertexIndices) {
                polygon.normalIndices.add(vertexIndex);
            }
        }
    }
}
