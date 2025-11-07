package org.firstinspires.ftc.teamcode;
public class CalculatorAvansat
{
    public static void main(String[] args)
    {
        int a = 10,b = 3,putere = 1;
        System.out.println("=== CALCULATOR AVANSAT === \n");
        System.out.println("Numarul 1: " + a);
        System.out.println("Numarul 2: " + b + "\n");
        System.out.println("Rezultate:");
        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));
        System.out.println(a + " * " + b + " = " + (a * b));
        System.out.println(a + " / " + b + " = " + (a / b));
        System.out.println(a + " % " + b + " = " + (a % b));
        for(int i = 0;i<= b - 1;i++)
        {
            putere *= a;
        }
        System.out.println(putere);
    }
}
