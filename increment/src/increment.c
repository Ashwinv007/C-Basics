/*
 ============================================================================
 Name        : increment.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
int a=10,b;
setbuf(stdout, NULL);
b=++a;
printf("%d ;",a);
printf("%d",b);
return EXIT_SUCCESS;
}
