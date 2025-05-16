package org.example;

public class InitArrayExample {
    public static void main(String[] args) {
//        declare variable array and initialize it with an object
        final int ARRAY_LENGTH = 10;
       int[] array = new int[ARRAY_LENGTH];

       for(int counter = 0; counter < array.length; counter++) {
           array[counter] = 2 + 4 * counter;
       }
        System.out.printf("%s%8s%n","Index","Value");

        for(int counter = 0; counter < array.length; counter++){
            System.out.printf("%5d%8d%n", counter,array[counter]);
        }
    }
}
