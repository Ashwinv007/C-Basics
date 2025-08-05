/*
 ============================================================================
 Name        : SwapArray.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	int i,limit,array1[100],array2[100],temp[100];
	setbuf(stdout, NULL);
printf("Enter the size of arrays. ");
scanf("%d",&limit);

printf("Enter the values of Array1: \n");
for(i=0;i<limit;i++){
	scanf("%d",&array1[i]);
}
printf("Enter the values of Array2: \n");
for(i=0;i<limit;i++){
	scanf("%d",&array2[i]);
}

printf("|| Before Swapping ||\n");
printf("Array1: ");
for(i=0;i<limit;i++){
	printf("%d\t",array1[i]);
}
printf("\nArray2: ");

for(i=0;i<limit;i++){
	printf("%d\t",array2[i]);

}



for(i=0;i<limit;i++){
	temp[i]=array1[i];
	array1[i]=array2[i];
	array2[i]=temp[i];
}

printf("\n|| After Swapping ||\n");
printf("Array1: ");
for(i=0;i<limit;i++){
	printf("%d\t",array1[i]);
}
printf("\nArray2: ");
for(i=0;i<limit;i++){
	printf("%d\t",array2[i]);
}

	return EXIT_SUCCESS;
}
