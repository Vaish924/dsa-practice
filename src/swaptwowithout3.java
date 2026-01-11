public class swaptwowithout3 {
    public static void main(String[] args)
    {
        int a=3;
        int b=2;
        find(a,b);
    }
    static void find(int a,int b)
    {
        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println("a is:"+a);
        System.out.println("b is:"+b);
    }
}
