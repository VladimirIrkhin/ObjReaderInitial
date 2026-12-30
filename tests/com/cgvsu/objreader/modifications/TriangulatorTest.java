package com.cgvsu.objreader.modifications;
import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import com.cgvsu.modifications.Triangulator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Consumer;

public class TriangulatorTest {
    @Test
    public void testSimpleTriangulation(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));


        Polygon p = new Polygon();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(0, 1, 2, 3));
        p.setVertexIndices(arr);
        m.polygons.add(p);


        Model r = Triangulator.triangulate(m);

        Assertions.assertEquals(2, r.polygons.size());
        Assertions.assertEquals(3, r.polygons.get(0).getVertexIndices().size());
        Assertions.assertEquals(3, r.polygons.get(1).getVertexIndices().size());
    }

    @Test
    public void testSimpleTriangulationForTriangle(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));


        Polygon p = new Polygon();
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(0, 1, 2));
        p.setVertexIndices(arr);
        m.polygons.add(p);


        Model r = Triangulator.triangulate(m);

        Assertions.assertEquals(1, r.polygons.size());
        Assertions.assertEquals(3, r.polygons.get(0).getVertexIndices().size());
    }

    @Test
    public void testSimpleTriangulationNotTriangles(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));


        Polygon p = new Polygon();
        m.polygons.add(p);

        p = new Polygon();
        p.getVertexIndices().add(0);
        m.polygons.add(p);
        p = new Polygon();
        p.getVertexIndices().addAll(Arrays.asList(0, 1));
        m.polygons.add(p);


        Model r = Triangulator.triangulate(m);

        Assertions.assertEquals(0, r.polygons.size());
    }

    @Test
    public void testSimpleTriangulationVerticesExist(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));

        Polygon p = new Polygon();
        p.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2, 3)));
        m.polygons.add(p);

        Model r = Triangulator.triangulate(m);

        Assertions.assertEquals(4, r.vertices.size());
    }

    @Test
    public void testSimpleTriangulationVerticesNotSame(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));

        Polygon p = new Polygon();
        p.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2, 3)));
        m.polygons.add(p);

        Model r = Triangulator.triangulate(m);

        Assertions.assertEquals(4, r.vertices.size());
        m.vertices.add(new Vector3f(1, 1, 1));
        Assertions.assertEquals(5, m.vertices.size());
        Assertions.assertEquals(4, r.vertices.size());
    }

    @Test
    public void testSimpleTriangulationTexturesNotSame(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));
        m.textureVertices.add(new Vector2f(1, 1));
        m.textureVertices.add(new Vector2f(1, 2));
        m.textureVertices.add(new Vector2f(2, 5));


        Polygon p = new Polygon();
        p.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2, 3)));
        m.polygons.add(p);

        Model r = Triangulator.triangulate(m);

        Assertions.assertEquals(m.textureVertices.size(), r.textureVertices.size());
        m.textureVertices.add(new Vector2f(100, 100));
        Assertions.assertNotEquals(m.textureVertices.size(), r.textureVertices.size());
    }

    @Test
    public void testSimpleTriangulationNormalsNotSame(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));
        m.normals.add(new Vector3f(1, 1, 1));
        m.normals.add(new Vector3f(1, 2, 1));
        m.normals.add(new Vector3f(2, 5, 1));

        Polygon p = new Polygon();
        p.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2, 3)));
        m.polygons.add(p);

        Model r = Triangulator.triangulate(m);

        Assertions.assertEquals(m.normals.size(), r.normals.size());
        m.normals.add(new Vector3f(100, 100, 100));
        Assertions.assertNotEquals(m.normals.size(), r.normals.size());
    }

    @Test
    public void testSimpleTriangulationTexturesInPolygon(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));
        m.textureVertices.add(new Vector2f(1, 1));
        m.textureVertices.add(new Vector2f(1, 2));
        m.textureVertices.add(new Vector2f(2, 5));


        Polygon p = new Polygon();
        p.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2, 3)));
        p.setTextureVertexIndices(new ArrayList<>(Arrays.asList(1, 0, 2, 0)));
        m.polygons.add(p);

        Model r = Triangulator.triangulate(m);

        Assertions.assertEquals(2, r.polygons.size());
        Assertions.assertEquals(3, r.polygons.get(0).getTextureVertexIndices().size());
        Assertions.assertEquals(3, r.polygons.get(1).getTextureVertexIndices().size());
    }

    @Test
    public void testSimpleTriangulationNormalsInPolygon(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));
        m.normals.add(new Vector3f(1, 1, 1));
        m.normals.add(new Vector3f(1, 2, 1));
        m.normals.add(new Vector3f(2, 5, 1));


        Polygon p = new Polygon();
        p.setVertexIndices(new ArrayList<>(Arrays.asList(0, 1, 2, 3)));
        p.setNormalIndices(new ArrayList<>(Arrays.asList(1, 0, 2, 0)));
        m.polygons.add(p);

        Model r = Triangulator.triangulate(m);

        Assertions.assertEquals(2, r.polygons.size());
        Assertions.assertEquals(3, r.polygons.get(0).getNormalIndices().size());
        Assertions.assertEquals(3, r.polygons.get(1).getNormalIndices().size());
    }

    private static Polygon createPolygon(List<Integer> v, List<Integer> t, List<Integer> n){
        Polygon p = new Polygon();

        if (v != null) {
            p.getVertexIndices().addAll(new ArrayList<>(v));
        }
        if (t != null) {
            p.getTextureVertexIndices().addAll(new ArrayList<>(t));
        }
        if (n != null) {
            p.getNormalIndices().addAll(n);
        }
        return p;
    }

    @Test
    public void testSimpleTriangulationTexturesInPolygonNotCopyWhenLessOrMore(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));
        m.textureVertices.add(new Vector2f(1, 1));
        m.textureVertices.add(new Vector2f(1, 2));
        m.textureVertices.add(new Vector2f(2, 5));

        m.polygons.add(createPolygon(List.of(0, 1, 2, 3), List.of(1, 0, 2, 0), null));
        m.polygons.add(createPolygon(List.of(3, 2, 1, 0), List.of(1, 0, 2), null));
        m.polygons.add(createPolygon(List.of(2, 1, 3, 0), List.of(1, 0, 2, 0, 1), null));

        Model r = Triangulator.triangulate(m);

        Assertions.assertEquals(6, r.polygons.size());
        int[] expected = {3, 3, 0, 0, 0, 0};
        for (int i = 0; i < expected.length; i++){
            Assertions.assertEquals(expected[i], r.polygons.get(i).getTextureVertexIndices().size());
        }
    }

    @Test
    public void testSimpleTriangulationNormalsInPolygonNotCopyWhenLess(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));
        m.normals.add(new Vector3f(1, 1, 1));
        m.normals.add(new Vector3f(1, 2, 1));
        m.normals.add(new Vector3f(2, 5, 1));

        m.polygons.add(createPolygon(List.of(0, 1, 2, 3), null, List.of(1, 0, 2, 0)));
        m.polygons.add(createPolygon(List.of(3, 2, 1, 0), null, List.of(1, 0, 2)));
        m.polygons.add(createPolygon(List.of(2, 1, 3, 0), null, List.of(1, 0, 2, 0, 1)));

        Model r = Triangulator.triangulate(m);

        Assertions.assertEquals(6, r.polygons.size());
        int[] expected = {3, 3, 0, 0, 0, 0};
        for (int i = 0; i < expected.length; i++){
            Assertions.assertEquals(expected[i], r.polygons.get(i).getNormalIndices().size());
        }
    }

    @Test
    public void testSimpleTriangulationDeepCopyVertices(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));
        m.polygons.add(createPolygon(List.of(0, 1, 2, 3), null, null));

        Model r = Triangulator.triangulate(m);

        testArrays(m.vertices, r.vertices, Assertions::assertEquals);

        for (int i = 0; i < m.vertices.size(); i++){
            m.vertices.get(i).x += 1;
        }

        testArrays(m.vertices, r.vertices, Assertions::assertNotEquals);
    }

    @Test
    public void testSimpleTriangulationDeepCopyNormals(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));
        m.normals.add(new Vector3f(1, 2, 3));
        m.normals.add(new Vector3f(4, 5, 6));
        m.normals.add(new Vector3f(9, 8, 7));
        m.polygons.add(createPolygon(List.of(0, 1, 2, 3), null, null));

        Model r = Triangulator.triangulate(m);

        testArrays(m.normals, r.normals, Assertions::assertEquals);

        for (int i = 0; i < m.normals.size(); i++){
            m.normals.get(i).x += 1;
        }

        testArrays(m.normals, r.normals, Assertions::assertNotEquals);

    }

    @Test
    public void testSimpleTriangulationDeepCopyTextures(){
        Model m = new Model();
        m.vertices.add(new Vector3f(0, 0, 0));
        m.vertices.add(new Vector3f(0, 1, 0));
        m.vertices.add(new Vector3f(1, 1, 0));
        m.vertices.add(new Vector3f(1, 0, 0));
        m.textureVertices.add(new Vector2f(1, 2));
        m.textureVertices.add(new Vector2f(4, 5));
        m.textureVertices.add(new Vector2f(9, 8));
        m.polygons.add(createPolygon(List.of(0, 1, 2, 3), null, null));

        Model r = Triangulator.triangulate(m);

        testArrays(m.textureVertices, r.textureVertices, Assertions::assertEquals);

        for (int i = 0; i < m.textureVertices.size(); i++){
            m.textureVertices.get(i).x += 1;
        }

        testArrays(m.textureVertices, r.textureVertices, Assertions::assertNotEquals);
    }

    private static <T> void testArrays(List<T> a, List<T> b, BiConsumer<T, T> check){
        Assertions.assertEquals(a.size(), b.size());
        for (int i = 0; i < a.size(); i++){
            check.accept(a.get(i), b.get(i));
        }
    }
}
