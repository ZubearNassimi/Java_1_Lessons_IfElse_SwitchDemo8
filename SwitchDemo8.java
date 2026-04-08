package Lessons.IfElse;

import java.util.*;

public class SwitchDemo8
{
    public static void main(String[]args)
    {
        Scanner scanner= new Scanner(System.in);
        System.out.println("enter an integer for year");
        int year= scanner.nextInt();

        double interestRate;

        switch (year)
        {
            case 7: interestRate = 7.25;
                break;
            case 25: interestRate = 8.50;
                break;
            case 30: interestRate = 9.0;
                break;

            default: System.out.println ("Wrong Year, enter 7, 15 or 30");

        }
    }
}