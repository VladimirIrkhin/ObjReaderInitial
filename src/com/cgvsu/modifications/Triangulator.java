package com.cgvsu.modifications;
import com.cgvsu.Copyable;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;


import java.util.ArrayList;
import java.util.List;

public class Triangulator {
    private static <T extends Copyable<T>> void copy(ArrayList<T> from, ArrayList<T> to){
        for (T v : from){
            to.add(v.copy());
        }
    }

    public static Model triangulate(Model m) {
        Model result = new Model();
        copy(m.vertices, result.vertices);
        copy(m.textureVertices, result.textureVertices);
        copy(m.normals, result.normals);
        for (Polygon p : m.polygons){
            result.polygons.addAll(triangulatePolygon(p));
        }
        return result;
    }

    private static List<Polygon> triangulatePolygon(Polygon p){
        List<Polygon> ans = new ArrayList<>();
        for (int i = 1; i < p.getVertexIndices().size() - 1; i++){
            Polygon t = new Polygon();
            t.setVertexIndices(extract3(p.getVertexIndices(), 0, i, i + 1));

            if (p.getTextureVertexIndices().size() == p.getVertexIndices().size()) {
                t.setTextureVertexIndices(extract3(p.getTextureVertexIndices(), 0, i, i + 1));
            }

            if (p.getNormalIndices().size() == p.getVertexIndices().size()) {
                t.setNormalIndices(extract3(p.getNormalIndices(), 0, i, i + 1));
            }
            ans.add(t);
        }
        return ans;
    }

    private static ArrayList<Integer> extract3(List<Integer> data, int idx1, int idx2, int idx3){
        int a = data.get(idx1);
        int b = data.get(idx2);
        int c = data.get(idx3);
        ArrayList<Integer> res = new ArrayList<>();
        res.add(a);
        res.add(b);
        res.add(c);
        return res;
    }
}
