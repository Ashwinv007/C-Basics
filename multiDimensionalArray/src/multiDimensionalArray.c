/*
 ============================================================================
 Name        : multiDimensionalArray.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	int i,j,values[100][100],rowLength,colLength;
	setbuf(stdout, NULL);
printf("Enter Array Row length. ");
scanf("%d",&rowLength);
printf("Enter Array Column length. ");
scanf("%d",&colLength);
printf("Enter Array Values: \n");
for(i=0;i<rowLength;i++){
	for(j=0;j<colLength;j++){
		scanf("%d",&values[i][j]);
	}
}

printf("Entered Multi Dimensional Array values are: \n");
for(i=0;i<rowLength;i++){
	for(j=0;j<colLength;j++){
		printf("%d\t",values[i][j]);
	}printf("\n");
}
return EXIT_SUCCESS;
}
