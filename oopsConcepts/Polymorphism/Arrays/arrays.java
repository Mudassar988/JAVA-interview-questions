package oopsConcepts.Polymorphism.Arrays;

import java.util.Arrays;

public class arrays {
    public static void main(String[] args) {
        int num[] = new int[4];
        for (int i = 0; i < num.length; i++) {
            num[i] = i;
            // System.out.println("nums[i] -" +num[i]);

        }

        // Different ways of assigning the values to an array

        // 1. Manual way of assigning

        int[] arr = new int[3];
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;

        // 2. Assign at time of Dexlration

        int[] arrDecl = { 10, 20, 30 };

        // 3. Using normal for loop

        int[] arrFor = new int[3];

        for (int i = 0; i < arrFor.length; i++) {
            arrFor[i] = i * 10;
        }

        // Using Arrays.fill() to assign one constant value in whole array

        int[] arrFill = new int[4];
        Arrays.fill(arrFill, 100);

        // Using Lambda function

        int arrLambda[] = new int[5];
        Arrays.setAll(arrLambda, i -> i + 1);
        for (int j : arrLambda) {
            System.out.println(j);
        }
    }

}
