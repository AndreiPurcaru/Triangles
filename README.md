## Decisions & Assumptions

- Simple Java 25 application, minimal libraries since the task at hand was small enough. List of libraries:
  
  - SL4J. Tried the Java Logger initially, but it's not up to par with the more widely used libraries.
  - AssertJ. Cleaner and easier to read assertions.

- All classes are in the same package, but we can also refactor and group domain objects and modularise when we have more info.

- Simple "service" for the logic, could always put it behind an interface and have implementers for it but that seemed overengineered for this exercise.

- The parsing could be extracted to its own service if we need to do more parsing or Jackson could be introduced to handle this properly.

- Main is just a basic CLI, the input could be switched at any time to a controller or a client.

- The assignment specifies numbers, interpreting this as integers but the code is the same for anything else, can be switched upon more context.

- Guava would have been useful for its precondition checks. Decided against it since it brings a lot of baggage into this small app.

- An LLM agent was used to generate the tests based on my provided requirements. The rest of the code was written by me. A bug on the Triangle check was caught by one of the LLM proposed tests.

- The exercise mentioned an executable Java application, so I am assuming it being run as follows:

```bash
java Main.java 10 10 15
```
