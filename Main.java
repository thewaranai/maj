import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество элементов массива: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.print("Введите элементы массива через пробел: ");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        Integer majority = findMajority(arr);

        if (majority != null) {
            System.out.println("Мажоритарный элемент: " + majority);
        } else {
            System.out.println("Мажоритарный элемент не найден");
        }

        scanner.close();
    }

    public static Integer findMajority(int[] arr) {
        if (arr.length == 0) {
            return null;
        }

        int element = arr[0];
        int count = 1;


        for (int i = 1; i < arr.length; i++) {
            if (count == 0) {
                element = arr[i];
                count = 1;
            } else if (arr[i] == element) {
                count++;
            } else {
                count--;
            }
        }
        count = 0;
        for (int num : arr) {
            if (num == element) {
                count++;
            }
        }

        if (count > arr.length / 2) {
            return element;
        } else {
            return null;
        }
    }
}