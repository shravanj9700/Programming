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

    Ans  = (int)argv[1] + (int)argv[2];  // WARNING

    printf("Addition is : %d\n",Ans);

    return 0;
}