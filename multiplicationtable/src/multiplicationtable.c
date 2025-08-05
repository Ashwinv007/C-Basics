/*
 ============================================================================
 Name        : multiplicationtable.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	int i,limit;
	setbuf(stdout, NULL);
printf("Enter a number: ");
scanf("%d",&limit);
for(i=1;i<=10;i++){
	printf("%d x %d = %d\n",i,limit,i*limit);
}
	return EXIT_SUCCESS;
}
