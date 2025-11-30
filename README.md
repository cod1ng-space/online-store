# Online Store - Интернет-магазин

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue.svg)](https://www.postgresql.org/)
[![Maven](https://img.shields.io/badge/Maven-3.8.6-blue.svg)](https://maven.apache.org/)

## 📋 Описание проекта

Полнофункциональный REST API для интернет-магазина, разработанный с использованием Spring Boot. Приложение предоставляет функционал для управления каталогом продуктов, клиентами и заказами.

### Основной функционал

- ✅ **Каталог продуктов**: просмотр, поиск, фильтрация по категориям
- ✅ **Корзина покупок**: добавление/удаление товаров, обновление количества
- ✅ **Оформление заказов**: создание заказов с проверкой наличия товара
- ✅ **Управление клиентами**: регистрация, обновление информации
- ✅ **Выбор способа оплаты**: наличные, карта, онлайн-банкинг, электронные кошельки
- ✅ **Управление статусами заказов**: отслеживание состояния заказа
- ✅ **Автоматическое управление остатками**: обновление количества товара при заказе

### Технологический стек

- **Backend**: Spring Boot 3.2.0, Spring Data JPA, Hibernate
- **База данных**: PostgreSQL 15
- **Миграции**: Flyway
- **Валидация**: Jakarta Bean Validation
- **Маппинг**: MapStruct
- **Документация API**: Swagger/OpenAPI 3.0
- **Тестирование**: JUnit 5, Mockito, Spring Boot Test
- **Сборка**: Maven

## 🏗️ Архитектура

Проект следует многослойной архитектуре:

```
com.store
├── model/          # Entity классы (JPA сущности)
├── repository/     # Spring Data JPA репозитории
├── dto/            # Data Transfer Objects
├── mapper/         # MapStruct мапперы
├── service/        # Бизнес-логика
├── controller/     # REST контроллеры
├── exception/      # Обработка исключений
└── config/         # Конфигурация приложения
```

### Сущности и связи

```
Customer (1) -----> (1) Cart (1) -----> (*) CartItem (*) <----- (1) Product
    |                                                                  ^
    |                                                                  |
    +---> (*) Order (1) -----> (*) OrderItem (*) -----------------------+
```

- **Customer**: клиент магазина (имеет одну корзину)
- **Cart**: корзина покупок клиента
- **CartItem**: товар в корзине
- **Product**: товар в каталоге
- **Order**: заказ клиента
- **OrderItem**: товарная позиция в заказе

## 🚀 Быстрый старт

### Предварительные требования

- Java 17 или выше
- Maven 3.8+
- PostgreSQL 15+
- Git

### 1. Клонирование репозитория

```bash
git clone https://github.com/cod1ng-space/online-store.git
cd online-store
```

### 2. Настройка базы данных PostgreSQL

Запустите скрипт:

```bash
chmod +x setup_database.sh
./setup_database.sh
```

### 3. Настройка приложения

Отредактируйте `src/main/resources/application.yml` при необходимости:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/online_store
    username: postgres
    password: postgres  # Измените на ваш пароль
```

### 4. Сборка проекта

```bash
mvn clean install
```

### 5. Запуск приложения

```bash
mvn spring-boot:run
```

Или запустите собранный JAR:

```bash
java -jar target/online-store-1.0.0.jar
```

Приложение запустится на `http://localhost:8080`

## 📚 API Документация

После запуска приложения откройте Swagger UI:

```
http://localhost:8080/swagger-ui.html
```

### Основные эндпоинты

#### Products (Продукты)

- `GET /api/products` - Получить все продукты
- `GET /api/products/{id}` - Получить продукт по ID
- `GET /api/products/category/{category}` - Фильтр по категории
- `GET /api/products/search?keyword={keyword}` - Поиск продуктов
- `POST /api/products` - Создать новый продукт
- `PUT /api/products/{id}` - Обновить продукт
- `DELETE /api/products/{id}` - Удалить продукт

#### Customers (Клиенты)

- `GET /api/customers` - Получить всех клиентов
- `GET /api/customers/{id}` - Получить клиента по ID
- `GET /api/customers/email/{email}` - Найти клиента по email
- `POST /api/customers` - Зарегистрировать клиента
- `PUT /api/customers/{id}` - Обновить данные клиента
- `DELETE /api/customers/{id}` - Удалить клиента

#### Orders (Заказы)

- `GET /api/orders` - Получить все заказы
- `GET /api/orders/{id}` - Получить заказ по ID
- `GET /api/orders/customer/{customerId}` - Заказы клиента
- `POST /api/orders` - Создать заказ
- `PATCH /api/orders/{id}/status` - Изменить статус заказа
- `POST /api/orders/{id}/cancel` - Отменить заказ

#### Cart (Корзина)

- `GET /api/cart/customer/{customerId}` - Получить корзину клиента
- `POST /api/cart/customer/{customerId}/items` - Добавить товар в корзину
- `PUT /api/cart/customer/{customerId}/items/{itemId}` - Обновить количество товара
- `DELETE /api/cart/customer/{customerId}/items/{itemId}` - Удалить товар из корзины
- `DELETE /api/cart/customer/{customerId}` - Очистить корзину

## 🧪 Примеры использования API

Все примеры использования API можно найти в файле `API_EXAMPLES.md`.

### 1. Просмотр каталога продуктов

```bash
curl -X GET "http://localhost:8080/api/products?activeOnly=true"
```
![get-products](screenshots/get-products.png)

### 2. Поиск продуктов

```bash
curl -X GET "http://localhost:8080/api/products/search?keyword=ноутбук"
```
![search-product](screenshots/search-product.png)

### 3. Создание клиента

```bash
curl -X POST "http://localhost:8080/api/customers" \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Иван",
    "lastName": "Петров",
    "email": "ivan.petrov@example.com",
    "phoneNumber": "+79001234567",
    "address": "ул. Пушкина, д. 10",
    "city": "Москва",
    "postalCode": "101000"
  }'
```

![register-client](screenshots/register-client.png)

### 4. Добавить товар в корзину
```bash
curl -X POST "http://localhost:8080/api/cart/customer/1/items" \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 2
  }'
```
![post-cart](screenshots/post-cart.png)
### 5. Создание заказа

```bash
curl -X POST "http://localhost:8080/api/orders" \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "paymentMethod": "CREDIT_CARD",
    "notes": "Доставить до 18:00",
    "items": [
      {
        "productId": 1,
        "quantity": 2
      },
      {
        "productId": 5,
        "quantity": 1
      }
    ]
  }'
```

![post-order](screenshots/post-order.png)

### 6. Обновление статуса заказа

```bash
curl -X PATCH "http://localhost:8080/api/orders/6/status?status=CONFIRMED"
```

![patch-order](screenshots/patch-order.png)

## 🧪 Тестирование

### Запуск всех тестов

```bash
mvn test
```

Проект включает:
- Unit тесты для сервисов
- Integration тесты для контроллеров
- Тесты для репозиториев

## 🗃️ Структура базы данных

### Таблица: customers

| Поле         | Тип          | Описание              |
|--------------|--------------|-----------------------|
| id           | BIGSERIAL    | Первичный ключ        |
| first_name   | VARCHAR(50)  | Имя                   |
| last_name    | VARCHAR(50)  | Фамилия               |
| email        | VARCHAR(100) | Email (уникальный)    |
| phone_number | VARCHAR(20)  | Телефон               |
| address      | VARCHAR(255) | Адрес                 |
| city         | VARCHAR(100) | Город                 |
| postal_code  | VARCHAR(20)  | Почтовый индекс       |
| created_at   | TIMESTAMP    | Дата создания         |
| updated_at   | TIMESTAMP    | Дата обновления       |

### Таблица: products

| Поле           | Тип             | Описание              |
|----------------|-----------------|-----------------------|
| id             | BIGSERIAL       | Первичный ключ        |
| name           | VARCHAR(100)    | Название товара       |
| description    | VARCHAR(1000)   | Описание              |
| price          | DECIMAL(10,2)   | Цена                  |
| stock_quantity | INTEGER         | Количество на складе  |
| category       | VARCHAR(50)     | Категория             |
| image_url      | VARCHAR(255)    | URL изображения       |
| active         | BOOLEAN         | Активен ли товар      |
| created_at     | TIMESTAMP       | Дата создания         |
| updated_at     | TIMESTAMP       | Дата обновления       |

### Таблица: orders

| Поле           | Тип             | Описание              |
|----------------|-----------------|-----------------------|
| id             | BIGSERIAL       | Первичный ключ        |
| customer_id    | BIGINT          | FK на customers       |
| total_amount   | DECIMAL(10,2)   | Общая сумма           |
| status         | VARCHAR(20)     | Статус заказа         |
| payment_method | VARCHAR(20)     | Способ оплаты         |
| notes          | VARCHAR(500)    | Примечания            |
| created_at     | TIMESTAMP       | Дата создания         |
| updated_at     | TIMESTAMP       | Дата обновления       |

### Таблица: order_items

| Поле              | Тип             | Описание              |
|-------------------|-----------------|-----------------------|
| id                | BIGSERIAL       | Первичный ключ        |
| order_id          | BIGINT          | FK на orders          |
| product_id        | BIGINT          | FK на products        |
| quantity          | INTEGER         | Количество            |
| price_at_purchase | DECIMAL(10,2)   | Цена на момент покупки|
| subtotal          | DECIMAL(10,2)   | Промежуточная сумма   |

### Таблица: carts

| Поле        | Тип       | Описание                    |
|-------------|-----------|-----------------------------|
| id          | BIGSERIAL | Первичный ключ              |
| customer_id | BIGINT    | FK на customers (уникальный)|
| created_at  | TIMESTAMP | Дата создания               |
| updated_at  | TIMESTAMP | Дата обновления             |

### Таблица: cart_items

| Поле       | Тип          | Описание              |
|------------|--------------|-----------------------|
| id         | BIGSERIAL    | Первичный ключ        |
| cart_id    | BIGINT       | FK на carts           |
| product_id | BIGINT       | FK на products        |
| quantity   | INTEGER      | Количество            |
| price      | DECIMAL(10,2)| Цена                  |
| added_at   | TIMESTAMP    | Дата добавления       |

## 🔧 Flyway миграции

Миграции находятся в `src/main/resources/db/migration/`:

- `V1__Create_initial_schema.sql` - Создание всех таблиц и индексов
- `V2__Insert_sample_data.sql` - Тестовые данные (клиенты и продукты)
- `V3__Insert_sample_orders.sql` - Примеры заказов

Flyway автоматически применяет миграции при запуске приложения.

## 📊 Примеры данных

После запуска приложения будут доступны:

- **5 клиентов** с тестовыми данными
- **25 товаров** в 5 категориях:
  - Electronics (электроника)
  - Clothing (одежда)
  - Home & Garden (дом и сад)
  - Books (книги)
  - Sports (спорт)
- **5 примеров заказов** с различными статусами

## 🔒 Обработка ошибок

Приложение включает глобальную обработку исключений:

- `ResourceNotFoundException` (404) - Ресурс не найден
- `DuplicateResourceException` (409) - Дублирование ресурса
- `InsufficientStockException` (400) - Недостаточно товара на складе
- `InvalidOrderException` (400) - Некорректный заказ
- `MethodArgumentNotValidException` (400) - Ошибки валидации
- `Exception` (500) - Внутренняя ошибка сервера

Формат ответа об ошибке:

```json
{
  "timestamp": "2025-11-30T12:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id : '999'",
  "path": "/api/products/999"
}
```

## 🎯 Особенности реализации

### Валидация данных

- Bean Validation на уровне DTO
- Проверка бизнес-правил в сервисном слое
- Валидация переходов статусов заказов

### Транзакционность

- `@Transactional` для операций изменения данных
- Автоматический откат при ошибках
- Изоляция транзакций

### Маппинг

- MapStruct для преобразования Entity ↔ DTO
- Избежание циклических зависимостей
- Оптимизация производительности

### Логирование

- SLF4J + Logback
- Разные уровни логирования для различных пакетов
- Логирование всех важных операций
