create table repairs(
    id bigint not null primary key auto_increment,
    name varchar(100) not null,
    experience_years int,
    brand varchar(100) not null,
    model varchar(100) not null,
    vehicle_year int,
    begin_date date,
    end_date date
);