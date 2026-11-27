create table if not exists accounts(
    account_id int primary key,
    customer_name varchar(100) not null,
    account_number varchar(50) not null unique,
    balance decimal(10,2),
    status varchar(50) default 'Active'
);