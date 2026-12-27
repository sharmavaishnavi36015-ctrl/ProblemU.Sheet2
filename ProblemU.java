package Sheet2;

import java.util.Scanner;

public class ProblemU {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int total = 0;
 
        for (int i = 1; i <= n; i++) {
            int number = i;
            int digitSum = 0;
 
            while (number > 0) {
                digitSum = digitSum + number % 10;
                number = number / 10;
            }
 
            if (digitSum >= a && digitSum <= b) {
                total = total + i;
            }
        }
 
        System.out.println(total);
    }
}
