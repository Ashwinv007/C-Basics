/*
 ============================================================================
 Name        : switchSample.c
 Author      : 
 Version     :
 Copyright   : Your copyright notice
 Description : Hello World in C, Ansi-style
 ============================================================================
 */

#include <stdio.h>
#include <stdlib.h>

int main(void) {
	int choice;
	setbuf(stdout, NULL);
	printf("||Enter Your Choice|| \n1 for Porotta. \n2 for Chicken Biriyani. \n3 for Mandhi. \n4 for Masala Dosa.");
	scanf("%d",&choice);
	switch(choice){
	case 1:
		printf("You have choosed Porotta.");
		break;

	case 2:
		printf("You have choosed Chicken Biriyani.");
		break;
	case 3:
		printf("You have choosed Mandhi.");
		break;
	case 4:
		printf("You have choosed Masala Dosa.");
		break;
	default:
		printf("Please check Menu and enter a valid choice.");

	}

return EXIT_SUCCESS;
}
