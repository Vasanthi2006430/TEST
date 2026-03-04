class A
{
    void m1() {
        System.out.println("it is instant method");
    }
    static void m2() {
        System.out.println("it is static method");
    }
}
class Tests1
{
    static void m3(){
        System.out.println("it is main class static method");
    }
    public static void main(String[] args) {
        A obj=new A();
        obj.m1();
        obj.m2();
        A.m2();
        Tests1 t=new Tests1();
        t.m3();
        Tests1.m3();
        m3();
    }
}
