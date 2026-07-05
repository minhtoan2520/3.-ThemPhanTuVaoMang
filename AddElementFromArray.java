import java.util.Scanner;

//BT them phan tu vao mang
public class AddElementFromArray {
    public static void main(String[] args) {
        // int[] array = new int[0];
        Scanner input = new Scanner(System.in);
        System.out.println("Nhap vao cac phan tu (cach nhau boi dau phay(,)): ");
        String str = input.nextLine();
        String[] array = str.split(",");

        System.out.print("Mang ban vua nhap la: [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);

            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
        System.out.println();

        System.out.println("nhap vao phan tu can them: ");
        String addNumber = input.nextLine();

        int index;

        do {
            System.out.println("Nhap vao vi tri can them: ");
            index = input.nextInt();
            if (index < 0 || index > array.length) {
                System.out.println("Vi tri khong hop le!");
            }
        } while (index < 0 || index > array.length);

        String[] newArray = new String[array.length + 1];
        int count = 0;
        for (int i = 0; i < newArray.length; i++) {
            if (i == index) {
                newArray[i] = addNumber;
            } else {
                newArray[i] = array[count];
                count++;
            }
        }

        System.out.print("Mang sau khi them phan tu: " + addNumber + " vao vi tri: " + index + " la: \n[ ");
        for (int i = 0; i < newArray.length; i++) {
            System.out.print(newArray[i]);
            if (i < newArray.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print(" ]");
        input.close();
    }
}