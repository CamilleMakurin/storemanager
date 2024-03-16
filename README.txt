Backend:

spring boot application with 2 profiles: prod and test

swagger: http://localhost:8080/swagger-ui/index.html





DB:
https://hevodata.com/learn/spring-boot-mysql/
MySql db:
root
root123

CREATE DATABASE storemanager;
USE storemanager;

CREATE USER 'storemanager'@'localhost';
GRANT ALL PRIVILEGES ON storemanager.* To 'storemanager'@'localhost' IDENTIFIED BY 'storemanager';



CREATE TABLE PRODUCT (
   id VARCHAR(500) NOT NULL PRIMARY KEY,
   name VARCHAR(500) NOT NULL,
   price VARCHAR(500) NOT NULL,
   pricePerKg VARCHAR(500) NOT NULL,
   imageLink VARCHAR(500) NOT NULL,
   source VARCHAR(500) NOT NULL,
);

