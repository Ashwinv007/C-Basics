/*
 ============================================================================
 Name        : swapping.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
int a,b,temp;
setbuf(stdout, NULL);
printf("Enter 2 numbers for swapping ");
scanf("%d%d", &a , &b);
printf("Before Swapping - a: %d ; b: %d ;",a,b);
temp=a;
a=b;
b=temp;
printf(" After Swapping- a: %d ; b: %d ;",a,b);



return EXIT_SUCCESS;
}
