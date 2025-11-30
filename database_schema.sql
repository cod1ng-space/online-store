-- SQL скрипт для ручного создания базы данных и структуры
-- Используйте этот скрипт, если не хотите использовать Flyway

-- Создание базы данных
CREATE DATABASE online_store;

-- Подключение к базе данных
\c online_store;

-- Создание таблицы клиентов
CREATE TABLE customers (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone_number VARCHAR(20) NOT NULL,
    address VARCHAR(255) NOT NULL,
    city VARCHAR(100),
    postal_code VARCHAR(20),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Создание таблицы продуктов
CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(1000),
    price DECIMAL(10, 2) NOT NULL,
    stock_quantity INTEGER NOT NULL DEFAULT 0,
    category VARCHAR(50) NOT NULL,
    image_url VARCHAR(255),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_price_positive CHECK (price > 0),
    CONSTRAINT chk_stock_non_negative CHECK (stock_quantity >= 0)
);

-- Создание таблицы заказов
CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    total_amount DECIMAL(10, 2) NOT NULL,
    status VARCHAR(20) NOT NULL,
    payment_method VARCHAR(20) NOT NULL,
    notes VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_customer FOREIGN KEY (customer_id) REFERENCES customers(id) ON DELETE CASCADE,
    CONSTRAINT chk_total_amount_non_negative CHECK (total_amount >= 0)
);

-- Создание таблицы элементов заказа
CREATE TABLE order_items (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INTEGER NOT NULL,
    price_at_purchase DECIMAL(10, 2) NOT NULL,
    subtotal DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_order FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    CONSTRAINT fk_product FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE RESTRICT,
    CONSTRAINT chk_quantity_positive CHECK (quantity > 0),
    CONSTRAINT chk_price_at_purchase_positive CHECK (price_at_purchase > 0),
    CONSTRAINT chk_subtotal_positive CHECK (subtotal > 0)
);

-- Создание индексов для оптимизации запросов
CREATE INDEX idx_products_category ON products(category);
CREATE INDEX idx_products_active ON products(active);
CREATE INDEX idx_orders_customer_id ON orders(customer_id);
CREATE INDEX idx_orders_status ON orders(status);
CREATE INDEX idx_orders_created_at ON orders(created_at);
CREATE INDEX idx_order_items_order_id ON order_items(order_id);
CREATE INDEX idx_order_items_product_id ON order_items(product_id);

-- Вставка тестовых данных
-- Клиенты
INSERT INTO customers (first_name, last_name, email, phone_number, address, city, postal_code) VALUES
('Иван', 'Иванов', 'ivan.ivanov@example.com', '+79001234567', 'ул. Ленина, д. 10, кв. 5', 'Москва', '101000'),
('Мария', 'Петрова', 'maria.petrova@example.com', '+79002345678', 'пр. Мира, д. 25, кв. 12', 'Санкт-Петербург', '190000'),
('Алексей', 'Сидоров', 'alexey.sidorov@example.com', '+79003456789', 'ул. Гагарина, д. 7', 'Новосибирск', '630000');

-- Продукты
INSERT INTO products (name, description, price, stock_quantity, category, active) VALUES
('Смартфон Samsung Galaxy S23', 'Флагманский смартфон', 79999.00, 50, 'Electronics', true),
('Ноутбук Apple MacBook Air M2', 'Ультратонкий ноутбук', 129999.00, 30, 'Electronics', true),
('Наушники Sony WH-1000XM5', 'Беспроводные наушники с ANC', 29999.00, 100, 'Electronics', true);

COMMENT ON DATABASE online_store IS 'База данных интернет-магазина Online Store';
