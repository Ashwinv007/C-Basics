/*
 ============================================================================
 Name        : array.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	int i,limit,a[100];
	setbuf(stdout, NULL);
printf("Enter a limit. ");
scanf("%d",&limit);
printf("Enter the array values: \n");
for(i=0;i<limit;i++){
	scanf("%d",&a[i]);
}
printf("\n || Entered array values || \n ");
for (i=0;i<limit;i++){
	printf("%d\t",a[i]);
}
return EXIT_SUCCESS;
}
