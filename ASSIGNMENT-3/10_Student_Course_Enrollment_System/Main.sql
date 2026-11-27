create table students(
    student_id int primary key,
    student_name varchar(100) not null,
    email varchar(150) not null unique,
    age int check(age>=17)
);
create table courses(
    course_id int primary key,
    course_name varchar(100) not null unique,
    duration_month int check (duration_month>0)
);

create table enrollements(
    employee_id int primary key,
    student_id int not null references students(student_id) ,
    course_id int  not null references courses(course_id),
    employee_status varchar(20) default 'Active',
    unique(student_id,course_id)
    
);