select c.customer_name,count(o.order_id)as order_count ,round(sum(o.amount),2)
from customers c
left join orders o
on  c.customer_id =o.customer_id 
GROUP BY c.customer_id, c.customer_name;