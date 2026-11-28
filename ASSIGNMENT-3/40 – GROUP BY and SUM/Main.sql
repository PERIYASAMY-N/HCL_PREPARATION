select product,sum(amount) as total_sales_amount from sales 
group by product ;