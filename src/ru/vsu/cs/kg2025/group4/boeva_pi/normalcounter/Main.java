package ru.vsu.cs.kg2025.group4.boeva_pi.normalcounter;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Если нет OBJ файлов, создаем тестовую модель.");

            createTestModel();
            return;
        }

        String inputFile = args[0];
        String outputFile = args.length > 1 ? args[1] : "output_with_normals.obj";

        try {
            // Загрузка модели
            System.out.println("Загрузка " + inputFile);
            Model model = ObjReader.read(inputFile);

            printModelInfo("до вычисления нормалей", model);

            System.out.println("Вычисление нормалей");
            NormalCalculator.calculateNormals(model);

            printModelInfo("после вычисления нормалей", model);

            System.out.println("Сохранение в файл: " + outputFile);
            ObjWriter.writeWithNormals(model, outputFile);

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void createTestModel() {
        try {
            System.out.println("Тестовая модель куба");
            Model model = createTestCube();

            // вычисление нормалей
            NormalCalculator.calculateNormals(model);

            ObjWriter.writeWithNormals(model, "test_cube.obj");

        } catch (Exception e) {
            System.err.println("Ошибка при создании тестовой модели: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void printModelInfo(String stage, Model model) {      //для анализа сложности модели и визуализации работы
        System.out.println("\n=== " + stage + " ===");
        System.out.println("Вершины: " + model.vertices.size());
        System.out.println("Текстурные координаты: " + model.textureVertices.size());
        System.out.println("Нормали: " + model.normals.size());
        System.out.println("Полигоны: " + model.polygons.size());
    }

    private static Model createTestCube() {
        Model model = new Model();

        // Вершины
        model.vertices.add(new Vector3(-1, -1, -1));
        model.vertices.add(new Vector3(1, -1, -1));
        model.vertices.add(new Vector3(1, 1, -1));
        model.vertices.add(new Vector3(-1, 1, -1));
        model.vertices.add(new Vector3(-1, -1, 1));
        model.vertices.add(new Vector3(1, -1, 1));
        model.vertices.add(new Vector3(1, 1, 1));
        model.vertices.add(new Vector3(-1, 1, 1));

        // Грани(2 треугольника)
        addTriangle(model, 0, 1, 2); //низ
        addTriangle(model, 0, 2, 3);
        addTriangle(model, 4, 6, 5); //верх
        addTriangle(model, 4, 7, 6);
        addTriangle(model, 0, 4, 1); //передняя грань
        addTriangle(model, 1, 4, 5);
        addTriangle(model, 1, 5, 2); // правая
        addTriangle(model, 2, 5, 6);
        addTriangle(model, 2, 6, 3); // задняя
        addTriangle(model, 3, 6, 7);
        addTriangle(model, 3, 7, 0); // левая
        addTriangle(model, 0, 7, 4);

        return model;
    }

    private static void addTriangle(Model model, int v1, int v2, int v3) {
        Polygon triangle = new Polygon();
        triangle.vertexIndices.add(v1);
        triangle.vertexIndices.add(v2);
        triangle.vertexIndices.add(v3);
        model.polygons.add(triangle);
    }
}