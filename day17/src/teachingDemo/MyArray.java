package teachingDemo;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MyArray<E> {
    Object[] elementData=new Object[10];
    int size=0;
    public static final int DEFAULT_CAPACITY=10;

    public MyArray(){
        elementData=new Object[DEFAULT_CAPACITY];
    }
    public MyArray(int initialCapacity){
        if(initialCapacity>0) {
            elementData = new Object[initialCapacity];
        }else  {
            throw new IllegalArgumentException("Illegal Capacity");
        }
    }

    public int getSize() {
        return size;
    }
    public void add(Object e){
        if(size==elementData.length){
            elementData=grow();
        }
        elementData[size++]=e;
    }
    public void add(int index,Object e){
        if(index<0 || index>size){
            throw new IllegalArgumentException("Illegal Index");
        }else if(size==elementData.length){
            elementData=grow();
        }
        System.arraycopy(elementData, index, elementData, index+1, size-index);
        elementData[index]=e;
        size++;
    }

    public Object remove(int index){
        if(index<0 || index>size){
            throw new IllegalArgumentException("Illegal Index");
        }
        Object e=elementData[index];
        System.arraycopy(elementData, index+1, elementData, index, size-index-1);
        size--;
        elementData[size]=null;
        return e;
    }
    public Object[]  grow(){
        return elementData=Arrays.copyOf(elementData,elementData.length+(elementData.length>>1));
    }

    public E get(int index){
        if(index<0 || index>=size){
            throw new IllegalArgumentException("Illegal Index");
        }else {
            return (E) elementData[index];
        }
    }
    public void clear(){
        elementData=new Object[DEFAULT_CAPACITY];
        size=0;
    }
}
