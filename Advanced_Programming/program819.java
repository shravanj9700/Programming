/*
    Harshad Number -> 
    ज्या संख्येला तिच्या अंकांच्या बेरजेने पूर्ण भाग जातो, त्या संख्येला Harshad Number म्हणतात.

    Ex. 18

    Addition = 1 + 8 = 9
    18 ÷ 9 = 2 → पूर्ण भाग जातो

    म्हणून 18 हा Harshad Number आहे.
*/

import java.io.*;

class program819
{
    public static void main(String A[])throws Exception
    {
        int iNo = 0;
        int iSum = 0;
        int iDigit = 0;
        int iTemp = 0;

        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter number : ");
        iNo = Integer.parseInt(bobj.readLine());

        iTemp = iNo;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iSum = iSum + iDigit;
            iNo = iNo / 10;
        }

        if(iTemp % iSum == 0)
        {
            System.out.println("It is Harshad number");
        }
        else
        {
            System.out.println("It is not Harshad number");
        }
    }
}