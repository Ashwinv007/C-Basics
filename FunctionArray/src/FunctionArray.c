/*
 ============================================================================
 Name        : FunctionArray.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

void getArray();
void displayArray();
int main(void) {
int userData[100],arrayLength;
setbuf(stdout,NULL);
printf("Enter array size: ");
scanf("%d",&arrayLength);
getArray(userData,arrayLength);
displayArray(userData,arrayLength);
return EXIT_SUCCESS;
}

void getArray(int userData[],int length){
	int i;

	printf("Enter array values: ");
	for(i=0;i<length;i++){
		scanf("%d",&userData[i]);
	}
}
void displayArray(int userData[],int length){
	int i;
	printf("Array Values are: \n");
	for(i=0;i<length;i++){
		printf("%d\n",userData[i]);
	}
}


