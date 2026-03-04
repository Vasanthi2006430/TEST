import java.util.Scanner;
class SI
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter amount p: ");
        int p=sc.nextInt();
        System.out.println("enter amount r: ");
        int r=sc.nextInt();
        System.out.println("enter time t: ");
        int t=sc.nextInt();
        int total=(p*t*r)/100;
        System.out.println("the intrest is: "+total);
    }
}
