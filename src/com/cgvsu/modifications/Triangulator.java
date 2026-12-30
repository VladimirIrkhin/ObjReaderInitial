package com.cgvsu.modifications;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;


import java.util.ArrayList;
import java.util.List;

public class Triangulator {
    public static Model triangulate(Model m) {
        Model result = new Model();
        result.vertices = new ArrayList<>(m.vertices);
        result.textureVertices = new ArrayList<>(m.textureVertices);
        result.normals = new ArrayList<>(m.normals);
        for (Polygon p : m.polygons){
            result.polygons.addAll(triangulatePolygon(p));
        }
        return result;
    }

    private static List<Polygon> triangulatePolygon(Polygon p){
        List<Polygon> ans = new ArrayList<>();
        for (int i = 1; i < p.getVertexIndices().size() - 1; i++){
            int a = p.getVertexIndices().get(0);
            int b = p.getVertexIndices().get(i);
            int c = p.getVertexIndices().get(i + 1);

            Polygon t = new Polygon();
            ArrayList<Integer> v = new ArrayList<>();
            v.add(a);
            v.add(b);
            v.add(c);
            t.setVertexIndices(v);

            if (p.getTextureVertexIndices().size() > 0) {
                int d = p.getTextureVertexIndices().get(0);
                int e = p.getTextureVertexIndices().get(i);
                int f = p.getTextureVertexIndices().get(i + 1);
                ArrayList<Integer> w = new ArrayList<>();
                w.add(d);
                w.add(e);
                w.add(f);
                t.setTextureVertexIndices(w);
            }

            if (p.getNormalIndices().size() > 0) {
                int d = p.getNormalIndices().get(0);
                int e = p.getNormalIndices().get(i);
                int f = p.getNormalIndices().get(i + 1);
                ArrayList<Integer> w = new ArrayList<>();
                w.add(d);
                w.add(e);
                w.add(f);
                t.setNormalIndices(w);
            }

            ans.add(t);

        }
        return ans;
    }
}
