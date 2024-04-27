## DESCRIPTION

Spring boot application with 2 profiles: 'prod' and 'test'.
The 'test' profile is used for local development.
Runs on JAVA 17.

## LOCAL RUN:

Run in IntelliJ idea community:

1. Add CLI arguments: `--spring.profiles.active=test`
2. Add VM arguments: `--add-opens=java.base/java.util=ALL-UNNAMED`
3. Working directory: `C:\dev\storemanager\service` (set your local one)
4. Main class: `com.storemanager.storemanager.StoremanagerApplication`
5. JDK 17

## SWAGGER:

Swagger URL: [http://localhost:9191/swagger-ui/index.html](http://localhost:9191/swagger-ui/index.html)

## DB:

Application uses MySql DB.
Setup for local run:

1. Download and install MySql server. On install setup root user password. Remember it! (I didn't and I regret it :) )
2. Connect to MySQL database with root user. I used DB Browser Intellij Idea plugin. You can use any client.
3. Create storemanager database: `CREATE DATABASE storemanager;`
4. Switch to storemanager database: `USE storemanager;`
5. Create storemanager user: `CREATE USER 'storemanager'@'localhost' IDENTIFIED BY 'storemanager321';`
6. Grant privileges for user: `GRANT ALL PRIVILEGES ON storemanager.* To 'storemanager'@'localhost';`
7. BOOM, that's it. Run The application to create objects.
   By default, application uses `spring.jpa.hibernate.ddl-auto=create` to drop and create tables on every startup.
   If required change value to `update` to have DB objects stored permanently in db and be updated if entity classes and relations between them were changed.

## AUTHENTICATION:
All application endpoints are secured with HTTP request interceptor that validates user token which must be present in requests header "token".
User can acquire token either by calling login endpoint and providing username and password or by registering new user via createUser endpoint.
