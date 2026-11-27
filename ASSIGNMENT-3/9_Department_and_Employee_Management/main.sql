create table departments(
    department_id int primary key,
    department_name unique not null,
    location varchar(100)
);
create table employees(
    employee_id int primary key,
    employee_name varchar(100) not null,
    email varchar(50) unique not null ,
    department_id int not null,
    salary decimal(10,2) check (salary>=0),
    employment_status varchar(20) default 'Active',
    foreign key(department_id) references departments(department_id) 
);