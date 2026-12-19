This lab demonstrates the publish-subscribe pattern.

Run this to compile the code:

```py flaskHttpServer.py```

use these commands to run the code:

```curl.exe -X POST -H "Content-Type: application/json" -d '{\"name\":\"Alice\",\"URI\":\"http://good.site.com\"}' http://localhost:5000/add-subscriber```

```curl.exe -X POST -H "Content-Type: application/json" -d '{\"name\":\"Grace\",\"URI\":\"http://grace.example.com\"}' http://localhost:5000/add-subscriber```

 ```curl.exe -X POST http://localhost:5000/list-subscribers```

 ```curl.exe --% -X POST -H "Content-Type: application/json" -d '{\"subject-update\":\"buy IBM\"}' http://localhost:5000/update-and-notify```

 use this command to run unit tests:

 ```self.assertNotIn("Alice", subscribers)```