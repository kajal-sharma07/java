import java.util. Scanner;
public class Electricity{

    Scanner sc=new Scanner(System.in);
    System.out.println ("please enter the unit"); 
    int unit=sc.nextInt();
    double amount=0.00;
    if(unit<=100)
        amount=unit*2.5;
    else if(unit>100 && unit<=200)
        amount=100*2.5+(unit-100)*3.5;
    else 
        amount=100*2.5+100*3.5+(unit-200)*5;
    if (amount >500){
         amount=amount+(amount*0.10);
    }
    System.out.println("total electricity amount="+amount)
  
    }
}
    
}
