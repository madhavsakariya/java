import java.util.Scanner;
public class P16Product {
    private int arr[];
    private int size;
    private int inputInteger;

    public P16Product(int[] arr, int size, int inputIntger) {
        this.arr = arr;
        this.size = size;
        this.inputInteger = inputIntger;
    }
    int findProduct(){
        int min=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return min*inputInteger;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int s = sc.nextInt();
        int arr[] = new int[s];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < s; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the input integer: ");
        int i = sc.nextInt();
        P16Product obj = new P16Product(arr, s, i);
        System.out.println("The product of the smallest element and the input integer is: "+obj.findProduct());
    }
}
