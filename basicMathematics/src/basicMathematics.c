/*
 ============================================================================
 Name        : basicMathematics.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	float number1,number2,result;
	int choice;
	setbuf(stdout,NULL);
printf("Enter 2 numbers: ");
scanf("%f%f", &number1,&number2);
printf("|| Enter Your Choice || \n1 for Addition. \n2 for Subtraction. \n3 for Multiplication. \n4 for Division.");
scanf("%d", &choice);
if(choice==1){
	result=number1+number2;
	printf("Result is: %f",result);
}else if(choice == 2){
	result = number1-number2;
	printf("Result is: %f",result);
}else if(choice==3){
	result = number1*number2;
	printf("Result is: %f",result);
}else if(choice==4){
	result=number1/number2;
	printf("Result is: %f",result);
}else{
	printf("Invalid Number. Please enter numbers from 1 to 4.");
}

return EXIT_SUCCESS;
}
