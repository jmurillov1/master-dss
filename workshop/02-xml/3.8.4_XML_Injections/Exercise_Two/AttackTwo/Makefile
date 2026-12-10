all: TargetServer.class xmlParser.class

TargetServer.class: TargetServer.java DoActionServlet.java LoginServlet.java ViewPageServlet.java
	javac -cp "./lib/*:." TargetServer.java DoActionServlet.java LoginServlet.java ViewPageServlet.java

xmlParser.class: xmlParser.java
	javac xmlParser.java

clean:
	rm -f *.class

