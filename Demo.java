public class Demo {
    static int a=10;
            int b=20;
            void simpledisplay(){
                System.out.println(a);
                System.out.println(b);
            }
            static void staticdisplay(){
                System.out.println(a);
                //System.out.println(b);
            }

    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.simpledisplay();
        obj.staticdisplay();
        staticdisplay();
    }
}
