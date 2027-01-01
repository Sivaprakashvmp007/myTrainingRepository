create table users(
username varchar(20) primary key,
password varchar(20) not null, 
enabled tinyint not null
);

create table authorities(

username varchar(20) not null,
authority varchar(20) not null,
foreign key (username) references users(username)
);

insert into users values ('raj','raj123',1);

insert into authorities values ('kavin','ROLE_USER')

select * from users
select * from authorities

--update users set password='{noop}abc123'

--table for bcrypt algorithm
create table members (username varchar(20) not null primary key, password varchar(100), enabled tinyint)

--password abc
insert into members values ('siva','{bcrypt}$2a$10$Mr14QMzhN/obA55orfkdtuh0TMP3iR96ppwwUwbDTJtRIwzye5o16',1)

insert into members values ('raj','{bcrypt}$2a$10$u/RhcTSzqykcRnxaGTPXkOoCxCrFfXLyVZmDduSinrH.uvdrb9oJu',1);

insert into members values ('kavin','{bcrypt}$2a$10$xSazrKgavjJhMO.X5B76LO/K20MzWAJ4bCaspmXE8Z2KmM/Hep13S',1);

create table roles
( username varchar(20) not null,
authority varchar(20) not null,
foreign key (username) references members(username)
);

insert into roles values ('siva','ROLE_ADMIN')
insert into roles values ('raj','ROLE_USER')
insert into roles values ('kavin','ROLE_USER')