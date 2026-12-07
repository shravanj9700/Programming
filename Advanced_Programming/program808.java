/*
    Factorial   -> 5!

    5 * 4 * 3 * 2 * 1
    1 * 2 * 3 * 4 * 5
    Answer  ->  120

    Factorial   -> 8!

    8 * 7 * 6 * 5 * 4 * 3 * 2 * 1
    1 * 2 * 3 * 4 * 5 * 6 * 7 * 8
    Answer  ->  40320


    Using long iFact

    There is no in-built function for factorial in java
*/

import java.io.*;

class program808
{
    public static void main(String A[])throws Exception
    {
        int iNo = 0;
        long iFact = 0;

        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter number : ");
        iNo = Integer.parseInt(bobj.readLine());

        iFact = 1;

        while(iNo != 0)
        {
            iFact = iFact * iNo;
            iNo--;
        }

        System.out.println("Factorial is : "+iFact);
    }
}