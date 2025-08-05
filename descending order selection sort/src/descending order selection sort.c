/*
 ============================================================================
 Name        : descending.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	int i,j,limit,values[100],temp;
	setbuf(stdout, NULL);
printf("Enter the size of an array ");
scanf("%d",&limit);
printf("Enter the values of array\n");
for(i=0;i<limit;i++){
	scanf("%d",&values[i]);
}

printf("|| Before Sorting ||\n");
for(i=0;i<limit;i++){
	printf("%d\t",values[i]);
}

for(i=0;i<limit-1;i++){
	for(j=i+1;j<limit;j++){
		if(values[i]<values[j]){
			temp=values[i];
			values[i]=values[j];
			values[j]=temp;
		}
	}
}
printf("\n|| After Sorting ||\n");
for(i=0;i<limit;i++){
	printf("%d\t",values[i]);
}


	return EXIT_SUCCESS;
}
