all:
	find * -name "*.java" > sources.txt
	javac @sources.txt

run:
	java it.firenze42.avaj.simulator.Simulator scenarios/scenario1.txt

clean:
	find it/* -name "*.class" -type f -delete
	rm -f sources.txt

re: clean all