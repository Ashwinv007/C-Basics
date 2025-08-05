/*
 ============================================================================
 Name        : sumOf2Darray.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	int i,j,rowLength,colLength,array1[100][100],array2[100][100];
	setbuf(stdout,NULL);
printf("Enter array rowLength: ");
scanf("%d",&rowLength);
printf("Enter array column length: ");
scanf("%d",&colLength);
printf("Enter values of Array 1: \n");
for(i=0;i<rowLength;i++){
	for(j=0;j<colLength;j++){
		scanf("%d",&array1[i][j]);
	}
}

printf("Enter values of Array2: \n");
for(i=0;i<rowLength;i++){
	for(j=0;j<colLength;j++){
		scanf("%d",&array2[i][j]);
	}
}

printf("Sum of 2 Array is: \n");
for(i=0;i<rowLength;i++){
	for(j=0;j<colLength;j++){
		printf("%d\t",array1[i][j]+array2[i][j]);
	}printf("\n");
}
return EXIT_SUCCESS;
}
