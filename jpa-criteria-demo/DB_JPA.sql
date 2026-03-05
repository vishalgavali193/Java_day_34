CREATE DATABASE jpa_criteria;

USE jpa_criteria;

CREATE TABLE item(
id INT PRIMARY KEY,
itemName VARCHAR(50),
itemPrice INT,
itemDescription VARCHAR(100)
);
select * from item;
select * from item where itemPrice>=1500;