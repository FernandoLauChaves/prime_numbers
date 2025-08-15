package com.prime_number;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrimeNumberNonRecursive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um Número maior que 1: ");
        int num = sc.nextInt();

        while(num <= 1){
            System.out.print("Número não é maior que 1, digite novamente: ");
            num =sc.nextInt();
        }

        List<Integer> primes = new ArrayList<>();
        findPrimeNumbers(num, primes);

        System.out.println("Os Números primos antes de " + num + " São: " + primes);
    }

    public static void findPrimeNumbers(int num, List<Integer> primes){
        if (num <= 1) {
            return;
        }
        for (int i = 2; i < num; i++) {
            if (isPrime(i)) {
                primes.add(i);
            }
        }
    }

    public static boolean isPrime(int num){
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
