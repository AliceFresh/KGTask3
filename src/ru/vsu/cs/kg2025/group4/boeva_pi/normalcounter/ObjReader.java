package ru.vsu.cs.kg2025.group4.boeva_pi.normalcounter;

import java.io.*;
import java.util.*;

public class ObjReader {

    public static Model read(String filename) throws IOException {
        Model model = new Model();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) {
                    continue; // Пропускаем пустые строки и комментарии
                }

                String[] tokens = line.split("\\s+");
                if (tokens.length == 0) continue;

                switch (tokens[0]) {
                    case "v":
                        parseVertex(tokens, lineNumber, model);
                        break;
                    case "vt":
                        parseTextureVertex(tokens, lineNumber, model);
                        break;
                    case "vn":
                        parseNormal(tokens, lineNumber, model);
                        break;
                    case "f":
                        parseFace(tokens, lineNumber, model);
                        break;
                }
            }
        }

        return model;
    }

    private static void parseVertex(String[] tokens, int lineNumber, Model model) {
        if (tokens.length < 4) {
            throw new RuntimeException("Error parsing vertex at line " + lineNumber +
                    ": expected 3 coordinates, got " + (tokens.length - 1));
        }

        try {
            float x = Float.parseFloat(tokens[1]);
            float y = Float.parseFloat(tokens[2]);
            float z = Float.parseFloat(tokens[3]);
            model.vertices.add(new Vector3(x, y, z));
        } catch (NumberFormatException e) {
            throw new RuntimeException("Error parsing vertex coordinates at line " + lineNumber);
        }
    }

    private static void parseTextureVertex(String[] tokens, int lineNumber, Model model) {
        if (tokens.length < 3) {
            throw new RuntimeException("Error parsing texture vertex at line " + lineNumber +
                    ": expected 2 coordinates, got " + (tokens.length - 1));
        }

        try {
            float u = Float.parseFloat(tokens[1]);
            float v = Float.parseFloat(tokens[2]);
            model.textureVertices.add(new Vector2(u, v));
        } catch (NumberFormatException e) {
            throw new RuntimeException("Error parsing texture coordinates at line " + lineNumber);
        }
    }

    private static void parseNormal(String[] tokens, int lineNumber, Model model) {
        if (tokens.length < 4) {
            throw new RuntimeException("Error parsing normal at line " + lineNumber +
                    ": expected 3 coordinates, got " + (tokens.length - 1));
        }

        try {
            float x = Float.parseFloat(tokens[1]);
            float y = Float.parseFloat(tokens[2]);
            float z = Float.parseFloat(tokens[3]);
            model.normals.add(new Vector3(x, y, z));
        } catch (NumberFormatException e) {
            throw new RuntimeException("Error parsing normal coordinates at line " + lineNumber);
        }
    }

    private static void parseFace(String[] tokens, int lineNumber, Model model) {
        if (tokens.length < 4) {
            throw new RuntimeException("Error parsing face at line " + lineNumber +
                    ": expected at least 3 vertices, got " + (tokens.length - 1));
        }

        Polygon polygon = new Polygon();

        for (int i = 1; i < tokens.length; i++) {
            String[] indices = tokens[i].split("/");

            // Индекс вершины (обязательный)
            if (indices[0].isEmpty()) {
                throw new RuntimeException("Error parsing face at line " + lineNumber +
                        ": missing vertex index");
            }

            int vertexIndex = Integer.parseInt(indices[0]) - 1; // OBJ индексы с 1
            if (vertexIndex < 0 || vertexIndex >= model.vertices.size()) {
                throw new RuntimeException("Error parsing face at line " + lineNumber +
                        ": vertex index out of bounds: " + (vertexIndex + 1));
            }
            polygon.vertexIndices.add(vertexIndex);

            // Текстурные координаты (опционально)
            if (indices.length > 1 && !indices[1].isEmpty()) {
                int textureIndex = Integer.parseInt(indices[1]) - 1;
                if (textureIndex < 0 || textureIndex >= model.textureVertices.size()) {
                    throw new RuntimeException("Error parsing face at line " + lineNumber +
                            ": texture index out of bounds: " + (textureIndex + 1));
                }
                polygon.textureVertexIndices.add(textureIndex);
            }

            // Нормали (опционально)
            if (indices.length > 2 && !indices[2].isEmpty()) {
                int normalIndex = Integer.parseInt(indices[2]) - 1;
                if (normalIndex < 0 || normalIndex >= model.normals.size()) {
                    throw new RuntimeException("Error parsing face at line " + lineNumber +
                            ": normal index out of bounds: " + (normalIndex + 1));
                }
                polygon.normalIndices.add(normalIndex);
            }
        }

        model.polygons.add(polygon);
    }
}