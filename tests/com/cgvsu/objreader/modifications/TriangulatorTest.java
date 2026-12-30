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
}
