/*
 ============================================================================
 Name        : grade.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	float markPercentage;
	setbuf(stdout, NULL);
printf("Enter your Marks Percentage ");
scanf("%f",&markPercentage);
if(markPercentage<50){
	printf("Failed");
}else if(markPercentage>=50 && markPercentage<=59){
	printf("E");
}else if(markPercentage>=60 && markPercentage<=69){
	printf("D");
}else if(markPercentage>=70 && markPercentage<=79){
	printf("C");
}else if(markPercentage>=80 && markPercentage<=89){
	printf("B");
}else if(markPercentage>=90 && markPercentage<=100){
	printf("A");
}else{
	printf("Please enter your correct Mark Percentage");
}

return EXIT_SUCCESS;
}
