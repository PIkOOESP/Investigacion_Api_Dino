CREATE DATABASE jurasico;

USE jurasico;

CREATE TABLE dinosaurio (
  id int primary key auto_increment,
  name varchar(255),
  scienceName varchar(255),
  dientes int,
  alive boolean
) 