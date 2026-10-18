
package week2;

import java.util.Random;

public class array_10 {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] num = new int[10];
        int i = 0;

        while (i < 10) {
            int a = rand.nextInt(1, 100);
            num[i] = a;
            System.out.println(num[i]);
            i++;
        }

        int min = num[0];
        int max = num[0];
        int j = 0;
        int odd = 0;
        int even = 0;

        while (j < 10) {
            if (num[j] < min) {
                min = num[j];
            }

            if (num[j] > max) {
                max = num[j];
            }
            if (num[j] % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            j++;
        }

        System.out.println("Minimum is: " + min);
        System.out.println("Maximum is: " + max);
        System.out.println("Even values: " + even);
        System.out.println("Odd values: " + odd);
    }
}
