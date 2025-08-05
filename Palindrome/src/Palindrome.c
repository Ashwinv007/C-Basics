/*
 ============================================================================
 Name        : Palindrome.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

int main(void) {
char textKey[100];
int i,len,temp,flag=0;
setbuf(stdout, NULL);
printf("Enter the text to check if it is palindrome or not. ");
scanf("%s",textKey);
len = strlen(textKey);
for(i=0;i<len/2;i++){
	temp=textKey[i];
	textKey[i]=textKey[len-i-1];
	textKey[len-i-1]=temp;
}

printf("Reversed Palindrom is: %s",textKey);
for(i=0;i<len/2;i++){
	if(textKey[i]!=textKey[len-i-1]){
		flag=1;
		break;
	}
}
if(flag==0){
	printf("\nThis word is Palindrome");
}else{
	printf("\nThis word is NOT a Palindrome");
}
return EXIT_SUCCESS;
}
