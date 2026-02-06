public class Count of digit {
    public static void main(String[]args)
    {
        Scanner sc=new scanner(System.in);
        System.out.println("enter the number");
        int num=nextInt();
        int count=0;
        while(num!=0)
        {
            int rem=num%10;
            count++;
            num=num/10;
        }
        System.out.println("the count of digit are"+count);

        }
    }
    
}
