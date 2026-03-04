import java.util.Scanner;
class Reading
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println();

        int x= sc.nextInt();
        System.out.println(x);

        int y=sc.nextInt();
        System.out.println(x*y);

        float f=sc.nextFloat();
        System.out.println(f);

        byte b=sc.nextByte();
        System.out.println(b);

        long l=sc.nextLong();
        System.out.println(l);

        short s=sc.nextShort();
        System.out.println(s);

        String t=sc.next();
        System.out.println(t);

        float r=sc.nextFloat();
        System.out.println(r);

        String str=sc.nextLine();
        System.out.println(str);

        char c=sc.next().charAt(0);
        System.out.println(c);

    }
}
