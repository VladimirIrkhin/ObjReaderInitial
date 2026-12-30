package com.cgvsu.math;

import com.cgvsu.Copyable;

import java.util.Objects;

// Это заготовка для собственной библиотеки для работы с линейной алгеброй
public class Vector2f implements Copyable<Vector2f>{
    public Vector2f(float x, float y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public Vector2f copy(){
        return new Vector2f(this.x, this.y);
    }

    public boolean equals(Vector2f other) {
        // todo: желательно, чтобы это была глобальная константа
        final float eps = 1e-7f;
        return Math.abs(x - other.x) < eps && Math.abs(y - other.y) < eps;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vector2f vector2f = (Vector2f) o;
        return this.equals(vector2f);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    public float x, y;
}
