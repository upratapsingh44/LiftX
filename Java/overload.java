import java.util.Scanner;
public class overload {
    public static void main(String args[])
    {
        int b,a,c,s;
        float h;
        Scanner st= new Scanner(System.in);
        System.out.println("enter all given numbers");
            b=st.nextInt();
            a=st.nextInt();        
            c=st.nextInt();
            s=st.nextInt();
            h=st.nextFloat();

        overload O=new overload();
            O.area(b,h);
            O.area(a,c);
            O.area(s);
    }
        void area (int b, float h)
        {
            float at;

        }
}
