package ru.vsu.cs.kg2025.group4.boeva_pi.normalcounter;

import java.io.*;

public class ObjWriter {

    public static void writeWithNormals(Model model, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {

            writer.write("# Vertices: " + model.vertices.size() + "\n");
            writer.write("# Normals: " + model.normals.size() + "\n");
            writer.write("# Polygons: " + model.polygons.size() + "\n\n");

            for (Vector3 vertex : model.vertices) {
                writer.write(String.format("v %.6f %.6f %.6f\n", vertex.x, vertex.y, vertex.z));
            }
            writer.write("\n");

            // Записываем нормали
            for (Vector3 normal : model.normals) {
                writer.write(String.format("vn %.6f %.6f %.6f\n", normal.x, normal.y, normal.z));
            }
            writer.write("\n");

            // Записываем полигоны с нормалями
            for (Polygon polygon : model.polygons) {
                writer.write("f");
                for (int i = 0; i < polygon.vertexIndices.size(); i++) {
                    int vertexIndex = polygon.vertexIndices.get(i) + 1; // OBJ индексы с 1
                    int normalIndex = polygon.normalIndices.get(i) + 1;
                    writer.write(String.format(" %d//%d", vertexIndex, normalIndex));
                }
                writer.write("\n");
            }
        }
    }
}