/*
 ============================================================================
 Name        : Pointer.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int * arrayname();
int main(void) {
int *p;
int i;
p=arrayname();
for(i=0;i<10;i++){
	printf("%d\n",*(p+i));
}
return EXIT_SUCCESS;
}

int * arrayname(){
	static int sampleArray[10]={1,2,3,4,5,6,7,8,9,0};
	return sampleArray;
}
