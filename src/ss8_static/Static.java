package ss8_static;
import java.util.Scanner;
import java.util.Stack;
public class Static {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            Stack<Integer> stack = new Stack<>();

            System.out.print("Nhap so luong phan tu: ");
            int n = sc.nextInt();

            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                System.out.print("Nhap arr[" + i + "]: ");
                arr[i] = sc.nextInt();
            }

            for (int i = 0; i < n; i++) {
                stack.push(arr[i]);
            }

            for (int i = 0; i < n; i++) {
                arr[i] = stack.pop();
            }

            System.out.println("Mang sau khi dao nguoc:");
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }

            sc.nextLine();

            System.out.print("\nNhap chuoi: ");
            String str = sc.nextLine();

            Stack<String> wStack = new Stack<>();

            String[] words = str.split(" ");

            for (int i = 0; i < words.length; i++) {
                wStack.push(words[i]);
            }

            String outp = "";

            while (!wStack.isEmpty()) {
                outp += wStack.pop() + " ";
            }

            System.out.println("Chuoi sau khi dao nguoc: " + outp);

            sc.close();
        }
}

