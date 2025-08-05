/*
 ============================================================================
 Name        : simpleInterest.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
int principal_amount;
float interestRate,numberOfYears,simpleInterest;
setbuf(stdout,NULL);
printf("Enter Principal amount: ");
scanf("%d",&principal_amount);
printf("Enter Interest Rate: ");
scanf("%f",&interestRate);
printf("Enter Number of Years: ");
scanf("%f",&numberOfYears);
simpleInterest=(principal_amount*interestRate*numberOfYears)/100;
printf("Your Simple Interest is: %f ",simpleInterest);


return EXIT_SUCCESS;
}
