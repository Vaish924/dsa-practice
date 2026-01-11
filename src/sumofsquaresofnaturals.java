public class sumofsquaresofnaturals {
    public static void main(String[] arg)
    {
        int n=2;
        find(n);
    }
    static void find(int n)
    {
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            sum=sum+(i*i);
        }
        System.out.println(sum);
    }
}
