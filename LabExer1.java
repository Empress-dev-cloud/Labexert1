package SecondYear.OOP;

import java.util.Scanner;

public class LabExer1 {


public static void plusFive(double a, double b)
{
    System.out.println((a + 5)+" and "+(b + 5));
}

public static void timestwo(double a, double b)
{
    System.out.println((a * 2)+" and "+(b * 2));
}

public static void showSquared(double a, double b)
{
    System.out.println((a * a)+" and "+(b * b));
}

public static void computePercent(double a, double b)
{
    double percent = (a / b) * 100;
    System.out.println("The percent of " + a + " to " + b + " is: " + percent + "%");
}


    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);

     System.out.print("Enter Your First Number: ");
     double user = input.nextDouble();
     
     System.out.print("Enter Your Second Number: ");
     double user1 = input.nextDouble();


     System.out.println("plusfive: ");
        plusFive(user, user1);

    System.out.println("times two: ");
        timestwo(user, user1);

        System.out.println("ShowSquared: ");
        showSquared(user, user1);

        System.out.println("Computed: ");
        computePercent(user, user1);

        input.close();
    }
}
