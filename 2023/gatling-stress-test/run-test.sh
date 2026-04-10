#!/bin/bash

./mvnw gatling:test \
  -Dgatling.simulationClass=BasicSimulation \
  -Dgatling.runDescription="DESCRICAO" \
  -Dgatling.resultsFolder=/home/rosivaldo-lucas/Downloads/gatling-maven-plugin-demo-scala-main/results

sleep 3

#curl -v "http://localhost:9999/contagem-pessoas"