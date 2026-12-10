select round(100*sum(Min(order_date)=Min(customer_pref_delivery_date))OVER()/COUNT(*) OVER(),2) AS immediate_percentage
from delivery
group by customer_id limit 1;