package ru.vsu.cs.kg2025.group4.boeva_pi.normalcounter;

public class Vector3 {    //ч, у, z
    public float x, y, z;

    public Vector3(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    // произведение
    public static Vector3 cross(Vector3 a, Vector3 b) {   //перпендик, нормаль
        return new Vector3(
                a.y * b.z - a.z * b.y,
                a.z * b.x - a.x * b.z,
                a.x * b.y - a.y * b.x
        );
    }

    public void normalize() {   //для корректных расчетов 1 нужна
        float length = (float) Math.sqrt(x * x + y * y + z * z);
        if (length > 0) {
            x /= length;
            y /= length;
            z /= length;
        }
    }

    //накопление нормалей
    public static Vector3 add(Vector3 a, Vector3 b) {
        return new Vector3(a.x + b.x, a.y + b.y, a.z + b.z);
    }

    @Override
    public boolean equals(Object o) {  //сравнение векторов, для тестов
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vector3 vector3f = (Vector3) o;
        return Float.compare(vector3f.x, x) == 0 &&
                Float.compare(vector3f.y, y) == 0 &&
                Float.compare(vector3f.z, z) == 0;
    }

    @Override
    public String toString() {
        return String.format("(%.3f, %.3f, %.3f)", x, y, z);
    }
}