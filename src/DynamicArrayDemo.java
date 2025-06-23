import java.lang.classfile.instruction.SwitchCase;
import java.util.*;

class DynamicArray{
    private static final int initialCapacity = 16;
    private int arr[];
    private int size;
    private int capacity;

    DynamicArray(){
        size = 0;
        arr = new int[initialCapacity];
        capacity = initialCapacity;
    }



    public void add(int val){
        if(size == capacity){
            expandArray();
        }
        arr[size++] = val;
        //size++
    }

    private void expandArray(){
        capacity *= 2;
        // capacity = capacity * 2;
        arr = java.util.Arrays.copyOf(arr,capacity); // it will
    }

    public void display(){

    }

    public void insertAtPos(){

    }

}


public class DynamicArrayDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int val,pos;
        DynamicArray list = new DynamicArray();
        while(true) {
            System.out.println("\n---------List Menu---------");
            System.out.println("1.Insert at End\n");
            System.out.println("2.Display the List\n");
            System.out.println("3.Insert at Specified position\n");
            System.out.println("4.Delete from Specified position\n");
            System.out.println("5.Exit\n");
            System.out.println("\n----------------------------------");
            System.out.println("Enter your choice: \t");
            int choice = scanner.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Enter the data: ");
                    val = scanner.nextInt();
                    list.add(val);
                    break;
                case 2:
                    list.display();
                    break;
                case 3:
                    System.out.println("Enter the position (pos starts at 0): ");
                    pos = scanner.nextInt();
                    if(pos<0){
                        System.out.println("Invalid Position!!!");
                        break;
                    }
                    System.out.println("Enter the data: ");
                    val = scanner.nextInt();
                    list.insertAtPos(pos,val);
                    break;
                case 4:
                    System.out.println("Enter the position (pos starts at 0): ");
                    pos = scanner.nextInt();
                    if(pos<0){
                        System.out.println("Invalid Position!!!");
                        break;
                    }
                    list.deleteAtPos(pos);
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice!!!");


            }
        }

    }
}
