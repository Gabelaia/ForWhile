package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("შეიყვანეთ სასურველი რიცხვი");
        int number = scanner.nextInt();

        while (number != 0){
            System.out.println("თქვენ შეიყვანეთ " + number);
            number=scanner.nextInt();
        }
        System.out.println("თქვენ შეიყვანეთ 0 და პროცესი დასრულდა");
        scanner.close();
    }
}


