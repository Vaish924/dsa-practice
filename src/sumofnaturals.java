public class sumofnaturals {
    public static void main(String[] args)
    {
        int n=4;
        check(n);

    }
    static void check(int n)
    {
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            sum=sum+i;
        }
        System.out.println(sum);
    }
}
