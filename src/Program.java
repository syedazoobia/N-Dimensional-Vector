import java.util.*;

public class Program {

    public void run() {
        Vector v1 = new Vector(Arrays.asList(5.0, 6.0, 7.0));
        Vector v2 = new Vector(Arrays.asList(8.0, 9.0, 10.0));

        System.out.println("FIRST VECTOR  = " + v1);
        System.out.println("SECOND VECTOR = " + v2);

        Vector sum = Vector_Operation.add(v1, v2);
        System.out.println("ADDITION: " + sum);

        Vector sub = Vector_Operation.subtract(v1, v2);
        System.out.println("SUBTRACTION: " + sub);

        double dot = Vector_Operation.dot(v1, v2);
        System.out.println("DOT PRODUCT: " + dot);

        Vector cross = Vector_Operation.cross(v1, v2);
        System.out.println("CROSS PRODUCT: " + cross);

        System.out.println("IS FIRST VECTOR EQUALS TO SECOND VECTOR?  " + v1.equals(v2));

        Vector v3 = v1.clone();
        System.out.println("THIRD VECTOR = " + v3);
        System.out.println("IS FIRST VECTOR EQUALS TO THIRD VECTOR? " + v1.equals(v3));

        System.out.println("Values inside v1:");
        for (double val : v1) {
            System.out.println(val);
        }
        
    }

}