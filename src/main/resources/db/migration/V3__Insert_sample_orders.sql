INSERT INTO orders (customer_id, total_amount, status, payment_method, notes) VALUES
(1, 82998.00, 'DELIVERED', 'CREDIT_CARD', 'Срочная доставка'),
(2, 129999.00, 'CONFIRMED', 'ONLINE_BANKING', NULL),
(3, 15998.00, 'PROCESSING', 'DEBIT_CARD', 'Подарочная упаковка'),
(4, 7998.00, 'PENDING', 'CASH', NULL),
(1, 24999.00, 'SHIPPED', 'CREDIT_CARD', 'Доставить после 18:00');

INSERT INTO order_items (order_id, product_id, quantity, price_at_purchase, subtotal) VALUES
(1, 1, 1, 79999.00, 79999.00),  -- Samsung Galaxy S23
(1, 20, 1, 2999.00, 2999.00);   -- Clean Code книга

INSERT INTO order_items (order_id, product_id, quantity, price_at_purchase, subtotal) VALUES
(2, 2, 1, 129999.00, 129999.00);  -- MacBook Air M2

INSERT INTO order_items (order_id, product_id, quantity, price_at_purchase, subtotal) VALUES
(3, 6, 1, 15999.00, 15999.00);  -- Зимняя куртка

INSERT INTO order_items (order_id, product_id, quantity, price_at_purchase, subtotal) VALUES
(4, 7, 1, 5999.00, 5999.00),    -- Levi's Jeans
(4, 16, 1, 1299.00, 1299.00),   -- Война и мир
(4, 17, 1, 899.00, 899.00);     -- Мастер и Маргарита

INSERT INTO order_items (order_id, product_id, quantity, price_at_purchase, subtotal) VALUES
(5, 11, 1, 24999.00, 24999.00);  -- Кофемашина
