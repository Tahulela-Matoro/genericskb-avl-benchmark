import java.util.Scanner;

/**
 * Entry point: lets the user pick which mode to run against the
 * GenericsKB.txt knowledge base.
 */
public class Welcome
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the code you wanna run 1...normal  2...test query and 3...experiment");
        int num = input.nextInt();
        if (num==1)
        {
            // Full run: load the knowledge base, then resolve every query in GenericsKB-queries.txt
            DataBase.populate("GenericsKB.txt");
            DataBase.queryData("GenericsKB-queries.txt");
        }
        else if (num==2)
        {
            // Same as above but against the small QueriesTest.txt sample, for quick manual checks
            DataBase.populate("GenericsKB.txt");
            DataBase.queryData("QueriesTest.txt");
        }
        else if (num==3)
        {
            // Benchmark mode: insert/search operation counts across increasing sample sizes
            DataBase.arrayApp("GenericsKB.txt");
        }
        input.close();
    }
}
