import java.util.*;
class switch2{
    public static void main(String [] args)
    {
        Scanner s= new Scanner(System.in);
        int choice,rev=0;
        System.out.println("enter your choice ");
        choice=s.nextInt();
        
        switch(choice)
        
        {
            
            case 1:
                int n,sum=0,a1,rem;
                System.out.println("enter the value of a1 ");
                a1=s.nextInt();
                n=a1;
                while(n!=0)
                {
                 rem=n%10;
                 sum=sum+(rem*rem*rem);
                 n=n/10;
                }
                if(a1==sum)
                {
                 System.out.print("armstrong no"+a1);
                }
                else{
                 System.out.print("Armston no. not ...");
                }
            break;
            
            case 2:
                System.out.print("Enter the NO. :- ");
                int b = s.nextInt();
                int m;
                m=b;
                while (m!=0){
                    int r = m%10;
                     rev =rev*10+r;
                    m=m/10;
                }
                if(b==rev){
                    System.out.println("Pandrolime No. "+b);
                }
                else {
                    System.out.println("Pandrolime not ..");
                }
            break;

            case 3:
                int flag=0;
                System.out.print("Enter the No. :- ");
                int i,c = s.nextInt();
                for(i=2;i<=c/2;i++){
                    if(c%i==0){
                        flag =1;
                        break;
                    }
                }
                if(flag ==0){
                    System.out.println("Prime no.");
                }
                else {
                    System.out.println("Prime No. not");
                }
            break;

            case 4:
                int arr[] = new int[10];
                System.out.println("Enter the length of array :- ");
                int l = s.nextInt();
                for (i=0;i<l;i++){
                    System.out.println("Enter the No :- ");
                    arr[i] = s.nextInt();
                }
                for (i=0;i<l;i++){
                    System.out.println(arr[i]);
            }

        }

    }
}