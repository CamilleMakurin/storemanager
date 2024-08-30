## DESCRIPTION

Oh, Storemanager, the beacon of hope for those of us who are just a tad bit too lazy to compare prices across various
Latvian shops. It's like having a personal shopper, but instead of a stylish assistant, you get a digital one that's so
efficient, it's practically a superhero.

But here's the kicker: it doesn't just find the cheapest prices for you; oh no, it's got this nifty feature where you
can save your favorite products and magically whisk them into a shopping list. Talk about making your life easier! It's
like having a personal assistant who not only knows where the best deals are but also remembers your favorite brands and
sizes.

And the cherry on top? It tells you exactly which shop to go to for each item. Because who has time to figure out which
store has the best deal on that one pair of socks you've been eyeing?

So, next time you're feeling overwhelmed by the thought of comparing prices across multiple shops, just remember:
Storemanager is your new best friend. It's the secret superpower you didn't know you needed.

## PROJECT STRUCTURE

The project is structured into two distinct modules, `server` and `webui`.

The server module serves as the backend, powered by a Spring Boot application, while the UI module is the frontend,
built with Angular.

## HOW TO RUN BACKEND TOGETHER WITH UI ON SINGLE SERVER

- To run application from Intellij Idea do following:

1. Run command:

`./gradlew server:buildui`

2. Run application from configurations as usual.

- OR just run following command from terminal:

` ./gradlew server:bootRun'
`
(The command will run application with default profile 'test'. If required to run with 'prod' profile run
this: `./gradlew server:bootRun --args='--spring.profiles.active=prod'`)


## HOW TO RUN APPLICATION IN DOCKER

Application can run in docker together with MySql database in separate containers.

1. Execute one of bat files depending on required environment:
 - docker-prod.bat, docker-test.bat, docker-ftest.bat

OR build server jar and run docker compose from docker directory:
    `docker-compose  -f docker-compose.ftest.yml up -d

## What scripts do?
# docker-test.bat, docker-ftest.bat:
1. Build UI
2. Copy UI files to resources directory of server
3. Build server jar
4. Run docker compose which builds application docker image based on Dockerfile where server jar is used

# docker-prod.bat
1. Build UI
2. Copy UI files to resources directory of server
3. Build server jar
4. Copy jar file, Dockerfile and docker-compose files to host server
5. Run docker compose on remote server

### Manual deployment steps:
cd ./storemanager 
docker container stop storemanager
docker container rm storemanager
docker image rm $(docker images --format="{{.Repository}} {{.ID}}" | grep storemanager-app | cut -d' ' -f2) 
docker compose -f docker-compose.prod.yml up -d


## TELEGRAM BOT

How to get token and chat id: https://gist.github.com/nafiesl/4ad622f344cd1dc3bb1ecbe468ff9f8a