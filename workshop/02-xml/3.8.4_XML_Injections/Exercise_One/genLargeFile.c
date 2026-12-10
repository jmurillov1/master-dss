#include <stdio.h>

int main(int argc, char ** argv) {

	FILE *largeFile = fopen("largeFile.xml", "w");
	if(largeFile == NULL) {
		printf("Unable to write file\n");
		return 0;
	}
	for(int i = 0; i <= 79999999; i++) {
		fprintf(largeFile, "<A%d>\n", i);
	}

	fclose(largeFile);
}
