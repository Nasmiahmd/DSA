public class Array {
    int [] arr;
    int capacity;
    int size;

    Array(int capacity){
        arr = new int[capacity];
        this.capacity = capacity;
        size = 0;
    }

    boolean insert(int index, int element){
        if (index < 0 || size >= capacity){
            System.out.println("Invalid index");
            return false;
        }
        for (int i = size; i > index; i--) {
            arr[i] = arr[i-1];
        }
        arr[index] = element;
        size++;
        return true;
    }

    int get(int index){
        if(index > size || index > capacity){
            System.out.println("Invalid index");
            return -0;
        }
        return arr[index];
    }

    void set(int index, int element){
        if(index > size || index > capacity){
            System.out.println("Invalid index");
        }
        arr[index] = element;
    }

    int search(int element){
        for (int i = 0; i < size; i++ ){
            if(arr[i] == element){
                return i;
            }
        }
        return -1;
    }

    void delete(int index){
        if(index > size || index > capacity){
            System.out.println("Invalid index");
        }
        for (int i = index; i < size; i++) {
            arr[i] = arr[i + 1];
        }
    }

    void display(){
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + "\t");
        }
        size--;
    }

    public static void main(String[] args) {
        Array arr1 = new Array(5);

        arr1.insert(0, 5);
        arr1.insert(1, 7);
        arr1.insert(2, 4);
        arr1.insert(3, 8);
//        arr1.insert(1, 3);
//        arr1.insert(1, 7);
        arr1.set(1,9);
        System.out.println("Element: " + arr1.get(3));
        System.out.println("Index: " + arr1.search(8));
        arr1.display();
        System.out.println();
        arr1.delete(2);
        arr1.display();
    }
}
