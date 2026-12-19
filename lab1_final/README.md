# Lab 1

This lab uses a HybridVehicle class to implement both gasoline and electric interfaces.

The ZIP file must be extracted and run in a code editor. 

It can be compiled with the following code:

```javac -cp junit-4.13.2.jar "./c/CarRunner.java" "./c/ElectricInterface.java" "./c/GasolineInterface.java" "./c/HybridVehicle.java" "./u/CarRunnerTests.java"```

The main function can be run with this command:

```java -cp "./" c.CarRunner```

The unittests can be run with this command:

```java -cp "junit-4.13.2.jar:hamcrest-core-1.3.jar:./" org.junit.runner.JUnitCore u.CarRunnerTests```