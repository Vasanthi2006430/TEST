import java.util.Scanner;
class Student_Form
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println();
        String s=sc.nextLine();
        int a=sc.nextInt();
        int r=sc.nextInt();
        String d=sc.next();
        System.out.println("________Student_form_________");
        System.out.println("Name       : "+s);
        System.out.println("Age        : "+a);
        System.out.println("Roll_NO    : "+r);
        System.out.println("department : "+d);

    }
}