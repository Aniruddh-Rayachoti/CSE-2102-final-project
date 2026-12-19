# Lab 3

This lab is the previous put into and tested with Maven.

(The recording is missing because the file was too large to upload.)

First, enter the my-app folder:
```
cd my-app
``` 
The code can be complied using this command:
```
mvn clean compile
```
Use this command to run main code:
```
mvn exec:java -Dexec.mainClass="com.mycompany.app.PizzaStore"
```
Use this command to run unittest:
```
mvn test
```
