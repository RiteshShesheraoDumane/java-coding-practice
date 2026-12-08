class Program34
{
    public static void main(String[] args)
    {
        int n = 5;

        for(int i = 1; i <= 9; i++)
        {
            for(int j = 1; j <= i && i <= n; j++)
            {
                if(i % 2 != 0)
                {
                    System.out.print((char)(i + 64));
                }
                else
                {
                    System.out.print((char)(i + 96));
                }
            }

            for(int j = 1; j <= 9-i && i > n; j++)
            {
                int k = 10 - i;

                if(k % 2 != 0)
                {
                    System.out.print((char)(k + 64));
                }
                else
                {
                    System.out.print((char)(k + 96));
                }
            }

            System.out.println();
        }
    }
}