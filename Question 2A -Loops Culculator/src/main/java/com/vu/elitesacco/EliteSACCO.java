/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.vu.elitesacco;
import java.util.Scanner;
/**
 *
 * @author ADIMIIN
 */
public class EliteSACCO {

    public static void calculateInvestmentForLoop() {
    Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of teachers: ");
        int n = scanner.nextInt();
        
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter principal amount for teacher " + i + ": ");
            double principal = scanner.nextDouble();
            System.out.print("Enter time period (years): ");
            int time = scanner.nextInt();
            
            double rate = 0.05; // 5% interest rate
            double amount = principal * Math.pow(1 + rate, time);
            System.out.printf("Teacher %d: Investment value after %d years: UGX %.2f%n", i, time, amount);
        }
        scanner.close();
    }
    
    // (ii) Using While Loop
    public static void calculateInvestmentWhileLoop() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of teachers: ");
        int n = scanner.nextInt();
        int i = 1;
        
        while (i <= n) {
            System.out.print("Enter principal amount for teacher " + i + ": ");
            double principal = scanner.nextDouble();
            System.out.print("Enter time period (years): ");
            int time = scanner.nextInt();
            
            double rate = 0.05;
            double amount = principal * Math.pow(1 + rate, time);
            System.out.printf("Teacher %d: Investment value after %d years: UGX %.2f%n", i, time, amount);
            i++;
        }
        scanner.close();
    }
    
    public static void main(String[] args) {
        calculateInvestmentForLoop();
        // or calculateInvestmentWhileLoop();
    }
}
