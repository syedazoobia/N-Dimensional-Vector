import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Objects;

public class Vector implements Cloneable, Iterable<Double> {
    private final List<Double> coordinates;
    
    public Vector(List<Double> coordinates){
        this.coordinates = new ArrayList<>(coordinates);
    }

    public double get(int i){
        return coordinates.get(i);
    }

    public void set (int i, double val){
        coordinates.set(i,val);
    }

    public int length(){
        return coordinates.size();
    }

 @Override
    public Vector clone() {
        return new Vector(new ArrayList<>(coordinates));
    }

    @Override
    public boolean equals(Object o){
        if( this == o)
            return true;
        if(!(o instanceof Vector))
            return false;
        Vector vector = (Vector) o;
        return Objects.equals(coordinates, vector.coordinates);
    }

    @Override
    public Iterator<Double> iterator(){
        return coordinates.iterator();
    }

    @Override 
    public String toString(){
        return coordinates.toString()
        .replace("[" , "< ")
        .replace("]" , " >");
    }

}
