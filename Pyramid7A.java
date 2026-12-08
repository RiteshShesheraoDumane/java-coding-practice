class Pyramid7A
{
    public static void main(String[] args) {

        int n = 5;

        for (int i = 1; i <= n; i++) {

            for (int j = i; j < n; j++) {
                System.out.print("-");
            }

            // Left side
            for (int j = n - i + 1; j <= n; j++) {
                if (j % 2 != 0) {
                    System.out.print((char)(j + 64));
                } else {
                    System.out.print((char)(j + 96));
                }
            }

            // Right side
            for (int j = n - 1; j >= n - i + 1; j--) {
                if (j % 2 != 0) {
                    System.out.print((char)(j + 64));
                } else {
                    System.out.print((char)(j + 96));
                }
            }

            System.out.println();
        }
    }
}