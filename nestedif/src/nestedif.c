/*
 ============================================================================
 Name        : nestedif.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	int number1,number2,number3;
	setbuf(stdout, NULL);
printf("Enter 3 numbers: ");
scanf("%d%d%d",&number1,&number2,&number3);
if(number1>number2){
	if(number1>number3){
		printf("%d is Greater.",number1);
	}else{
		printf("%d is Greater.",number3);
	}
}else{
	if(number2>number3){
		printf("%d is Greater.",number2);
	}else{
		printf("%d is Greater.",number3);
	}
}
return EXIT_SUCCESS;
}
