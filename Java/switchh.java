import java.util.Scanner;
class switchh {
    public static void main(String[] args)
    {
        int a=10,b=20,ch;
        System.out.println("enter your number..!");
        Scanner r =new Scanner(System.in);
        ch=r.nextInt();
        switch(ch) 
        {
            case 1:System.out.println("sum" + (a+b));
            break;

            case 2:System.out.println("sub" + (a-b));
            break;

            case 3:System.out.println("multiply" + (a*b));
            break;

            case 4:System.out.println("divide" + (a/b));
            break;

            default:System.out.println("invalid number");
        }


    }
}