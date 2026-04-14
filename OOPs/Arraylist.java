
class ArraylistFunction{
    int[] arr;
    int size = 0;
    int idx = 0;

    ArraylistFunction(int capacity){
        arr = new int[capacity];
    }

    int capacity(){
        return arr.length;
    }
    int get(int index){
        return arr[index];
    }

    void set(int index,int value){
        arr[index] = value;
    }

    void add(int ele){
        if(idx == arr.length){
            capacityIncrease();
        }
        arr[idx] = ele;
        idx++;
        size++;
    }

    void capacityIncrease(){
        int[] arr2 = new int[arr.length*2];
        for(int i=0;i<arr.length;i++){
            arr2[i] = arr[i];
        }
        arr = arr2;
    }
    void removeFromEnd(){
        idx--;
        size--;
    }

    void add(int index,int value){

        if(index < 0 || index > size){
            System.out.print("Invalid Index !");
            return;
        }
        if(size == arr.length){
            capacityIncrease();
        }
        for(int i=size-1;i>=index;i--){
            arr[i+1] = arr[i];
        }
        arr[index] = value;
        size++;
        idx++;
    }
    void remove(int index){

        if(index<0 || index>=size){
            System.out.println("Invalid Index !");
            return;
        }
        for(int i=index;i<size-1;i++){
            if(i==size-1) removeFromEnd();
            else arr[i] = arr[i + 1];
        }
        size--;
        idx--;
    }

    void display(){
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
public class Arraylist {
    public static void main(String[] args) {
        ArraylistFunction arr = new ArraylistFunction(3);
        arr.add(10);arr.add(20);arr.add(30);
        arr.add(40);arr.add(50);arr.add(60);
        arr.display();

        arr.remove(2);
        arr.display();

        //System.out.println(arr.size);

        // arr.add(2,25);
        // arr.display();

        // arr.set(1,19);
        // arr.display();
    }
}
