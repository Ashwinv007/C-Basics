/*
 ============================================================================
 Name        : SearchValueInArray.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	int i,limit,searchkey,a[100],flag=0;
	setbuf(stdout, NULL);
printf("Enter Array Size. ");
scanf("%d",&limit);
printf("Enter Array values. \n");
for(i=0;i<limit;i++){
	scanf("%d",&a[i]);
}
printf("Array Values are set.\n");

printf("Enter the number to search: ");
scanf("%d",&searchkey);
for(i=0;i<limit;i++){
	if(searchkey==a[i]){
		printf("%d found at position %d \n",searchkey,i+1);
flag=1;
		continue;
	}
}
if(flag==0){
	printf("Number not Found");
}

	return EXIT_SUCCESS;
}
