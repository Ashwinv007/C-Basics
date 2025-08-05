/*
 ============================================================================
 Name        : passOrFail.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
 float mark;
 setbuf(stdout, NULL);
printf("Enter Your Marks out of 100 ");
scanf("%f",&mark);
if(mark<101){
	if(mark>49){
		printf("Congratulations! You have Passed!");
	}else{
		printf("You have Failed. Keep trying until you succeed.");
	}
}else{
	printf("Entered Mark is invalid. Please enter correct mark");
}
	return EXIT_SUCCESS;
}
