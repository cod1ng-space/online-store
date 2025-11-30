INSERT INTO customers (first_name, last_name, email, phone_number, address, city, postal_code) VALUES
('Иван', 'Иванов', 'ivan.ivanov@example.com', '+79001234567', 'ул. Ленина, д. 10, кв. 5', 'Москва', '101000'),
('Мария', 'Петрова', 'maria.petrova@example.com', '+79002345678', 'пр. Мира, д. 25, кв. 12', 'Санкт-Петербург', '190000'),
('Алексей', 'Сидоров', 'alexey.sidorov@example.com', '+79003456789', 'ул. Гагарина, д. 7', 'Новосибирск', '630000'),
('Елена', 'Кузнецова', 'elena.kuznetsova@example.com', '+79004567890', 'ул. Советская, д. 15, кв. 20', 'Екатеринбург', '620000'),
('Дмитрий', 'Попов', 'dmitry.popov@example.com', '+79005678901', 'пр. Победы, д. 30', 'Казань', '420000');

INSERT INTO products (name, description, price, stock_quantity, category, image_url, active) VALUES
('Смартфон Samsung Galaxy S23', 'Флагманский смартфон с AMOLED экраном 6.1", процессором Snapdragon 8 Gen 2, 8GB RAM, 256GB памяти', 79999.00, 50, 'Electronics', 'https://example.com/images/samsung-s23.jpg', true),
('Ноутбук Apple MacBook Air M2', 'Ультратонкий ноутбук с процессором M2, 13.6" Retina дисплей, 8GB RAM, 256GB SSD', 129999.00, 30, 'Electronics', 'https://example.com/images/macbook-air.jpg', true),
('Наушники Sony WH-1000XM5', 'Беспроводные наушники с активным шумоподавлением, 30 часов работы', 29999.00, 100, 'Electronics', 'https://example.com/images/sony-headphones.jpg', true),
('Умные часы Apple Watch Series 9', 'Смарт-часы с OLED дисплеем, датчиками здоровья, GPS', 44999.00, 75, 'Electronics', 'https://example.com/images/apple-watch.jpg', true),
('Планшет iPad Air', 'Планшет с 10.9" Liquid Retina дисплеем, процессором M1, 64GB', 64999.00, 40, 'Electronics', 'https://example.com/images/ipad-air.jpg', true),

('Куртка зимняя North Face', 'Теплая зимняя куртка с пуховым наполнителем, водонепроницаемая', 15999.00, 60, 'Clothing', 'https://example.com/images/winter-jacket.jpg', true),
('Джинсы Levi''s 501', 'Классические джинсы прямого кроя, 100% хлопок', 5999.00, 120, 'Clothing', 'https://example.com/images/levis-jeans.jpg', true),
('Кроссовки Nike Air Max', 'Спортивные кроссовки с амортизацией Air, подходят для бега', 8999.00, 80, 'Clothing', 'https://example.com/images/nike-airmax.jpg', true),
('Свитер шерстяной', 'Теплый свитер из натуральной шерсти, различные размеры', 3999.00, 90, 'Clothing', 'https://example.com/images/wool-sweater.jpg', true),
('Платье вечернее', 'Элегантное вечернее платье, подходит для торжественных мероприятий', 12999.00, 25, 'Clothing', 'https://example.com/images/evening-dress.jpg', true),

('Кофеварка DeLonghi', 'Автоматическая кофеварка с капучинатором, 15 бар давления', 24999.00, 35, 'Home & Garden', 'https://example.com/images/coffee-maker.jpg', true),
('Пылесос Dyson V15', 'Беспроводной пылесос с лазерной технологией обнаружения пыли', 54999.00, 20, 'Home & Garden', 'https://example.com/images/dyson-vacuum.jpg', true),
('Комплект постельного белья', 'Постельное белье из сатина, двуспальный, 100% хлопок', 4999.00, 150, 'Home & Garden', 'https://example.com/images/bedding-set.jpg', true),
('Набор кастрюль Tefal', 'Набор из 5 кастрюль с антипригарным покрытием', 8999.00, 45, 'Home & Garden', 'https://example.com/images/cookware-set.jpg', true),
('Увлажнитель воздуха Xiaomi', 'Ультразвуковой увлажнитель с умным управлением через приложение', 3999.00, 70, 'Home & Garden', 'https://example.com/images/humidifier.jpg', true),

('Война и мир - Лев Толстой', 'Классический роман русской литературы, полное издание', 1299.00, 200, 'Books', 'https://example.com/images/war-and-peace.jpg', true),
('Мастер и Маргарита - Михаил Булгаков', 'Культовый роман о любви и мистике', 899.00, 180, 'Books', 'https://example.com/images/master-margarita.jpg', true),
('Преступление и наказание - Федор Достоевский', 'Психологический роман о нравственных исканиях', 799.00, 150, 'Books', 'https://example.com/images/crime-punishment.jpg', true),
('Алгоритмы. Построение и анализ', 'Фундаментальная книга по алгоритмам и структурам данных', 2999.00, 50, 'Books', 'https://example.com/images/algorithms.jpg', true),
('Clean Code - Robert Martin', 'Руководство по написанию чистого кода для программистов', 2499.00, 60, 'Books', 'https://example.com/images/clean-code.jpg', true),

('Коврик для йоги', 'Нескользящий коврик для йоги и фитнеса, толщина 6мм', 1999.00, 100, 'Sports', 'https://example.com/images/yoga-mat.jpg', true),
('Гантели разборные 20кг', 'Набор разборных гантелей с хромированными дисками', 4999.00, 40, 'Sports', 'https://example.com/images/dumbbells.jpg', true),
('Велосипед горный', 'Горный велосипед 27.5", алюминиевая рама, 21 скорость', 34999.00, 15, 'Sports', 'https://example.com/images/mountain-bike.jpg', true),
('Ракетка для большого тенниса', 'Профессиональная теннисная ракетка Wilson', 8999.00, 30, 'Sports', 'https://example.com/images/tennis-racket.jpg', true),
('Мяч футбольный Adidas', 'Официальный футбольный мяч, размер 5', 2999.00, 80, 'Sports', 'https://example.com/images/football.jpg', true);
