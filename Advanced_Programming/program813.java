/*
    Armstrong number

    x = 3 , y = 5

    3 * 3 * 3 * 3 * 3

    using while loop


    An Armstrong Number is a number in which the sum of each digit raised to
    the power of the total number of digits is equal to the original number.
*/

import java.io.*;

class program813
{
    public static void main(String A[])throws Exception
    {
        int x = 0, y = 0;
        int iPower = 0;

        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter number as a base : ");
        x = Integer.parseInt(bobj.readLine());

        System.out.println("Enter number as a power : ");
        y = Integer.parseInt(bobj.readLine());

        iPower = 1;

        while(y != 0)
        {
            iPower = iPower * x;
            y--;
        }

        System.out.println("Result is : "+iPower);
    }
}