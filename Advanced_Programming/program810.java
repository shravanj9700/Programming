/*
    Input : 145
    Output: It is strong number 
            
            because Multiplication of iFact and iDigit value are save in iFact
            so iFact is reset to 1

    iFact reset to 1 
*/

import java.io.*;

class program810
{
    public static void main(String A[])throws Exception
    {
        int iNo = 0;
        long iFact = 0;

        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter number : ");
        iNo = Integer.parseInt(bobj.readLine());

        iFact = 1;

        int iTemp = 0, iDigit = 0;
        long iSum = 0;

        iTemp = iNo;

        while(iNo != 0)
        {
            iDigit = iNo % 10;

            while(iDigit != 0)
            {
                iFact = iFact * iDigit;
                iDigit--;
            }

            iSum = iSum + iFact;
            iNo = iNo / 10;

            iFact = 1;
        }

        if(iSum == iTemp)
        {
            System.out.println("It is strong number");
        }
        else
        {
            System.out.println("It is not a strong number");
        }
    }
}