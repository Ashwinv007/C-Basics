/*
 ============================================================================
 Name        : break.c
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
printf("Enter a limit. ");
scanf("%d",&limit);
for(i=1;i<=limit;i++){
	printf("Ashwin \n");
if(i==5){
	continue;
}
	printf("V \n");
}
printf("Upcoming startup founder and Film celebrity");
return EXIT_SUCCESS;
}
