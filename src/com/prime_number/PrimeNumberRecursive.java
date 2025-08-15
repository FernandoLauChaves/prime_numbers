package com.prime_number;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrimeNumberRecursive {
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
        findPrimeNumbers(num - 1, primes);
        if(isPrime(num, 2)){
            primes.add(num);
        }
    }

    public static boolean isPrime(int num, int div){
        if(div*div > num){
            return true;
        }else if (num % div == 0){
            return false;
        }else{
            return isPrime(num, div+1);
        }
    }
}
