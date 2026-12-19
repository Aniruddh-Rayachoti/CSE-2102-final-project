# Lab 2

This lab shows an example of a Java factory pattern.

1. The code can be complied using this command:
```
javac -cp junit-4.13.2.jar "./c/CheesePizza.java" "./c/GlutenFreePizza.java" "./c/GreekPizza.java" "./c/PepperoniPizza.java" "./c/VeganPizza.java" "./c/Pizza.java" "./c/PizzaFactory.java" "./c/PizzaStore.java" "./u/PizzaTests.java"
```

2. Use this command to run main code:
```
java -cp "./" c.PizzaStore
```

3. Use this command to run unittest:
```
java -cp "junit-4.13.2.jar:hamcrest-core-1.3.jar:./" org.junit.runner.JUnitCore u.PizzaTests
```