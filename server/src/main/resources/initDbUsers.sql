--Script snippets to create databases and users for different environments
--prod db, prod user
CREATE DATABASE storemanager;
CREATE USER 'storemanager'@'localhost' IDENTIFIED BY 'storemanager321';
GRANT ALL PRIVILEGES ON storemanager.* To 'storemanager'@'localhost';

--test db, test user
CREATE DATABASE storemanager_test;
CREATE USER 'storemanager_test'@'localhost' IDENTIFIED BY 'storemanager321';
GRANT ALL PRIVILEGES ON storemanager_test.* To 'storemanager_test'@'localhost';

--functional test db, functional test user
CREATE DATABASE storemanager_ftest;
CREATE USER 'storemanager_ftest'@'localhost' IDENTIFIED BY 'storemanager321';
GRANT ALL PRIVILEGES ON storemanager_ftest.* To 'storemanager_ftest'@'localhost';
