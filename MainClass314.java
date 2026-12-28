class MainClass314
{
    public static void main(String[] args)
    {
        int a[] = {10, 50, 30, 90, 20};

        int max = a[0];
        int index = 0;

        for(int i = 1; i < a.length; i++)
        {
            if(a[i] > max)
            {
                max = a[i];
                index = i;
            }
        }

        int temp = a[0];
        a[0] = a[index];
        a[index] = temp;

        System.out.println(java.util.Arrays.toString(a));
    }
}