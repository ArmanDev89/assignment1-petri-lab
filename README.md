# Petri Lab

## 1. What the program does
Program creates Laboratory environment for microbes testing. It has dish and microbe methods. Every dish can contain microbes. Microbes have their parameters like name, specie type, energy, and size. After microbes added into the dish, dish is updated every tick. PetriDish has classes for feeding, removing dead microbes, finding the strongest(microbe that has the most energy) and etc. Then it has tests for data. All conditions to simulate a laboratory experiment. 

## 2. How to compile and run
```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots
![Main output 1](docs/screenshots/main1.png)
![Main output 2](docs/screenshots/main2.png)
![Main output 3](docs/screenshots/main3.png)
![Main output 4](docs/screenshots/main4.png)
![Main output 5](docs/screenshots/main5.png)
**Tests**
![Tests](docs/screenshots/tests.png)

## 4. Questions
**Why is there no setter for species, energy and generation?**

Specie can only be assigned once and cannot be changed later, while name can. Energy is regulated by ticks and we cannot interrupt and make one specific microbe stronger or weaker. Generation is also assigned automatically and it's not a value that can be changed. Otherwise, it wouldn't reflect a real laboratory conditions.


**Why does tick() save before?**

Because later in tick body microbes are divided, so count is changed, but we only need to iterate microbes that existed before this tick.


**A bug I met and how I fixed it**
In strongest() method code returned first alive microbe. There was extra if statement to check if strong equals null. I removed it, so that condition became correct and found strongest one.


## 5. AI use
Claude Code explained task, reviewed Microbe.java, found species error and wrote template for README.md.

Claude found mistakes in Petridish also.

Claude checked main and found mistakes in PetriTests.