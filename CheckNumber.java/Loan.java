import java.util.*;
public class Loan {
public static void main(String[] args)
{
    Scanner.sc=new scanner(System.in);
    System.out.println("age");
    int age=sc.nextInt;
      System.out.println("salary");
    int salary=sc.nextInt;
      System.out.println("credit_score");
    int credit_score=sc.nextInt;
    if(age<21) 
        System.out.println("loan rejected");
    else if(credit_score<650)
    {
        System.out.println("loan rejected");
    }
    else if(salary>=40000)
    {
        System.out.println("loan approved");
    }
    else if(salary>=25000 && !hasExistingLoan){
        System.out.println("Loan approved");
    }
        else {
            System.out.println("loan rejected");
        }
    }
}
