SELECT c.name
FROM customers AS c
LEFT JOIN orders AS o 
     ON c.id = o.customer_id
WHERE o.id IS NULL; -- There is no match when the LEFT JOIN returns null as o.id so that means this is the customer name we need to return.