all:
	find * -name "*.java" > sources.txt
	javac @sources.txt

run:
	java it.firenze42.avaj.simulator.Simulator scenarios/scenario1.txt

clean:
	rm -f *.class sources.txt

re: clean all