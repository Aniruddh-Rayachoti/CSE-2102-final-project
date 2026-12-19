# Lab 6

This lab demonstrates rest endpoints.

compile the code with this command:

```.\mvnw.cmd spring-boot:run```

code can be run with commands such as this:

```curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/email-address-valid?email="alan@ias.edu"```

```curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/email-address-valid?email="alan@iasedu"```

```curl.exe -X POST -H "Content-Type: application/json" http://localhost:8080/password-quality?password="1234aA!1"```

```curl.exe -X POST -H "Content-Type: application/json" http://localhost:8080/password-quality?password="1234"```

tests can be run with this command:

```.\mvnw.cmd test```