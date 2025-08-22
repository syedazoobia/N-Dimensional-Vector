import java.util.*;

public class Vector_Operation {

    public static Vector add(Vector v1, Vector v2) {
        if (v1.length() != v2.length()) {
            throw new IllegalArgumentException("VECTORS MUST HAVE SAME DIMENSION");
        }
        List<Double> result = new ArrayList<>();
        for (int i = 0; i < v1.length(); i++) {
            result.add(v1.get(i) + v2.get(i));
        }
        return new Vector(result);
    }

    public static Vector subtract(Vector v1, Vector v2){
        if(v1.length() != v2.length()){
            throw new IllegalArgumentException("VECTOR MUST HAVE SAME DIMENSION");
        }
        List<Double> result = new ArrayList<>();
        for(int i=0; i<v1.length(); i++){
            result.add(v1.get(i) - v2.get(i));
        }
        return new Vector(result);
    }

    public static double dot(Vector v1, Vector v2) {
        if (v1.length() != v2.length()) {
            throw new IllegalArgumentException("VECTOR MUST HAVE SAME DIMESION");
        }
        double result = 0.0;
        for (int i = 0; i < v1.length(); i++) {
            result += v1.get(i) * v2.get(i);
        }
        return result;
    }

    public static Vector cross(Vector v1, Vector v2){
        if(v1.length() != 3 || v2.length() != 3){
            throw new IllegalArgumentException("CROSS PRODUCT IS ONLY VALID FOR 3D DIMENSION");
        }
        double x = v1.get(1) * v2.get(2) - v1.get(2) * v2.get(1);
        double y = v1.get(2) * v2.get(0) - v1.get(0) * v2.get(2);
        double z = v1.get(0) * v2.get(1) - v1.get(1) * v2.get(0);
        return new Vector(List.of(x,y,z));
    }
}
