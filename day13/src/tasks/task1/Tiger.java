package tasks.task1;

import java.util.Objects;

public class Tiger implements Cloneable{
    double length;
    int weight;
    public Tiger(){}

    public double getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public Tiger(double length, int weight){
        this.length=length;
        this.weight=weight;
    }
    @Override
    public Tiger clone() throws CloneNotSupportedException {
        return (Tiger) super.clone();
    }
    @Override
    public String toString() {
        return length+" "+weight;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {return true;}
        if (!(obj instanceof Tiger)) {return false;}
        return this.length==((Tiger)obj).length&&this.weight==((Tiger)obj).weight;
    }

    @Override
    public int hashCode() {
        return Objects.hash(length, weight);
    }
}
