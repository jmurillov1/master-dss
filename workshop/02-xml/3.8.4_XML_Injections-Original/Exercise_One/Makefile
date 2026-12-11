all: xmlParser.java largeFile.xml
	@echo compile xmlParser.java
	javac xmlParser.java
	
largeFile.xml: genLargeFile.c
	@echo generating largeFile.xml
	gcc -o genLargeFile genLargeFile.c
	./genLargeFile
	rm genLargeFile

clean: 
	@echo removing parsers
	rm *.class
	@echo removing largeFile.xml
	rm largeFile.xml
