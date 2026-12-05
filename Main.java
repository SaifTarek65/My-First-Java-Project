import java.util.Scanner;
import java.io.PrintStream;

public class Main {
    public static void main(String[] args) {

        PrintStream output = System.out;
        Scanner input = new Scanner(System.in);
        System.out.println("Num Of Students: ");
        int numOfstud = input.nextInt();
        int[] arr = new int[numOfstud];
        for (int i = 0; i < numOfstud; i++) {

            System.out.print("Enter grade of student" + (i + 1) + ": ");
            int grades = input.nextInt();
            arr[i] = grades;

        }
        int Pcount = 0;
        int Fcount = 0;
        for (int i = 0; i < numOfstud; i++) {
            if (arr[i] >= 85) {
                output.println("Student" + (i + 1) + ": " + arr[i] + " -> A");
                Pcount++;
            } else if (arr[i] >= 70) {
                output.println("Student" + (i + 1) + ": " + arr[i] + " -> B");
                Pcount++;
            } else if (arr[i] >= 60) {
                output.println("Student" + (i + 1) + ": " + arr[i] + " -> C");
                Pcount++;
            } else if (arr[i] >= 51) {
                output.println("Student" + (i + 1) + ": " + arr[i] + " -> D");
                Pcount++;
            } else if (arr[i] <= 50) {
                output.println("Student" + (i + 1) + ": " + arr[i] + " -> F");
                Fcount++;
            }

        }
        int max = arr[0];
        int min = arr[0];
        int sum = 0;
        for (int i = 0; i < numOfstud; i++) {

            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }
            sum += arr[i];

        }
        int avg = sum / numOfstud;
        output.println("Hightest: " + max);
        output.println("Lowest: " + min);
        output.println("Avg: " + avg);
        output.println("Passed: " + Pcount);
        output.println("Faild: " + Fcount);
        System.out.println("SaifTarek65");

        input.close();

    }
}
