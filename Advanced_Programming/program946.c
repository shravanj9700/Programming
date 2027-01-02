// Addition of 2 numbers using command line argument 

// .\Myexe 10 11

#include<stdio.h>

int main(int argc, char *argv[])
{
    int Ans = 0;

    if(argc != 3)
    {
        printf("Invalid number of arguments\n");
        return -1;
    }

    Ans  = argv[1] + argv[2];   // ERROR  -> invalid operands to binary + (have 'char *' and 'char *')

    printf("Addition is : %d\n",Ans);

    return 0;
}