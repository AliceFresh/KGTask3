package ru.vsu.cs.kg2025.group4.boeva_pi.normalcounter;

import org.junit.Test;

public class Tests {

    @Test
    public void testCalculateNormalsForTriangle() {    //треугольник 1  в ху
        Model model = new Model();

        model.vertices.add(new Vector3(0, 0, 0));
        model.vertices.add(new Vector3(1, 0, 0));
        model.vertices.add(new Vector3(0, 1, 0));

        Polygon triangle = new Polygon();
        triangle.vertexIndices.add(0);
        triangle.vertexIndices.add(1);
        triangle.vertexIndices.add(2);
        model.polygons.add(triangle);

        NormalCalculator.calculateNormals(model);

        assert model.normals.size() == 3 : "Должно быть 3 нормали";

        // Нормаль по оси Z, нормали каждой точки равны
        Vector3 expectedNormal = new Vector3(0, 0, 1);
        assert vectorsEqual(model.normals.get(0), expectedNormal) : "Нормаль вершины 0 неверна";
        assert vectorsEqual(model.normals.get(1), expectedNormal) : "Нормаль вершины 1 неверна";
        assert vectorsEqual(model.normals.get(2), expectedNormal) : "Нормаль вершины 2 неверна";

        assert triangle.normalIndices.size() == 3 : "Должно быть 3 индекса нормалей";
        assert triangle.normalIndices.get(0) == 0 : "Индекс нормали 0 неверен";
        assert triangle.normalIndices.get(1) == 1 : "Индекс нормали 1 неверен";
        assert triangle.normalIndices.get(2) == 2 : "Индекс нормали 2 неверен";
    }

    @Test
    public void testCalculateNormalsForCube() {
        Model model = createTestCube();
        NormalCalculator.calculateNormals(model);

        assert model.normals.size() == 8 : "Должно быть 8 нормалей для куба";

        for (Vector3 normal : model.normals) {    //длина к 1
            float length = (float)Math.sqrt(
                    normal.x * normal.x + normal.y * normal.y + normal.z * normal.z
            );
            assert Math.abs(length - 1.0f) < 0.001f : "Нормаль не нормализована, длина: " + length;
        }
    }

    @Test
    public void testEmptyModel() {
        Model model = new Model();
        NormalCalculator.calculateNormals(model);

        assert model.normals.size() == 0 : "У пустой модели нет нормалей";
    }

    @Test
    public void testModelWithDegeneratePolygon() {    //точки на одной прямой
        Model model = new Model();

        model.vertices.add(new Vector3(0, 0, 0));
        model.vertices.add(new Vector3(1, 0, 0));
        model.vertices.add(new Vector3(2, 0, 0));

        Polygon degeneratePolygon = new Polygon();
        degeneratePolygon.vertexIndices.add(0);
        degeneratePolygon.vertexIndices.add(1);
        degeneratePolygon.vertexIndices.add(2);
        model.polygons.add(degeneratePolygon);

        NormalCalculator.calculateNormals(model);

        assert model.normals.size() == 3 : "Должно быть 3 нормали";
    }

    private boolean vectorsEqual(Vector3 a, Vector3 b) {  //сравнение нооималей с погрешностью, точнее обычного
        return Math.abs(a.x - b.x) < 1e-6f &&
                Math.abs(a.y - b.y) < 1e-6f &&
                Math.abs(a.z - b.z) < 1e-6f;
    }

    private Model createTestCube() {
        Model model = new Model();

        model.vertices.add(new Vector3(-1, -1, -1));
        model.vertices.add(new Vector3(1, -1, -1));
        model.vertices.add(new Vector3(1, 1, -1));
        model.vertices.add(new Vector3(-1, 1, -1));
        model.vertices.add(new Vector3(-1, -1, 1));
        model.vertices.add(new Vector3(1, -1, 1));
        model.vertices.add(new Vector3(1, 1, 1));
        model.vertices.add(new Vector3(-1, 1, 1));

        addTriangle(model, 0, 1, 2); // нижняя грань
        addTriangle(model, 0, 2, 3);
        addTriangle(model, 4, 6, 5); // верхняя
        addTriangle(model, 4, 7, 6);
        addTriangle(model, 0, 4, 1); // передняя
        addTriangle(model, 1, 4, 5);
        addTriangle(model, 1, 5, 2); // правая
        addTriangle(model, 2, 5, 6);
        addTriangle(model, 2, 6, 3); // задняя
        addTriangle(model, 3, 6, 7);
        addTriangle(model, 3, 7, 0); // левая
        addTriangle(model, 0, 7, 4);

        return model;
    }

    private void addTriangle(Model model, int v1, int v2, int v3) {
        Polygon triangle = new Polygon();
        triangle.vertexIndices.add(v1);
        triangle.vertexIndices.add(v2);
        triangle.vertexIndices.add(v3);
        model.polygons.add(triangle);
    }

    public static void main(String[] args) {
        Tests test = new Tests();

        test.testCalculateNormalsForTriangle();
        System.out.println("testCalculateNormalsForTriangle пройден");

        test.testCalculateNormalsForCube();
        System.out.println("testCalculateNormalsForCube пройден");

        test.testEmptyModel();
        System.out.println("testEmptyModel пройден");

        test.testModelWithDegeneratePolygon();
        System.out.println("testModelWithDegeneratePolygon пройден");

        System.out.println("\nВсе тесты пройдены успешно");
    }
}