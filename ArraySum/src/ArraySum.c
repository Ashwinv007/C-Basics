/*
 ============================================================================
 Name        : ArraySum.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	int i,limit,a[100],sum=0;
	setbuf(stdout, NULL);
printf("Enter Array size. ");
scanf("%d",&limit);
printf("Enter array values: \n");
for(i=0;i<limit;i++){
	scanf("%d",&a[i]);
}
for(i=0;i<limit;i++){
	sum=sum+a[i];
}

printf("Sum of the Array values is: %d",sum);
return EXIT_SUCCESS;
}
