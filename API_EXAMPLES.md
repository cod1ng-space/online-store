# API Examples Collection

Коллекция примеров запросов к API интернет-магазина.

## Products API

### 1. Получить все активные продукты
```bash
curl -X GET "http://localhost:8080/api/products?activeOnly=true" \
  -H "Accept: application/json"
```

### 2. Получить продукт по ID
```bash
curl -X GET "http://localhost:8080/api/products/1" \
  -H "Accept: application/json"
```

### 3. Поиск продуктов по ключевому слову
```bash
curl -X GET "http://localhost:8080/api/products/search?keyword=Samsung" \
  -H "Accept: application/json"
```

### 4. Получить продукты по категории
```bash
curl -X GET "http://localhost:8080/api/products/category/Electronics" \
  -H "Accept: application/json"
```

### 5. Получить все категории
```bash
curl -X GET "http://localhost:8080/api/products/categories" \
  -H "Accept: application/json"
```

### 6. Создать новый продукт
```bash
curl -X POST "http://localhost:8080/api/products" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Новый товар",
    "description": "Описание нового товара",
    "price": 9999.99,
    "stockQuantity": 100,
    "category": "Electronics",
    "imageUrl": "https://example.com/image.jpg",
    "active": true
  }'
```

### 7. Обновить продукт
```bash
curl -X PUT "http://localhost:8080/api/products/1" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Обновленное название",
    "description": "Обновленное описание",
    "price": 89999.99,
    "stockQuantity": 45,
    "category": "Electronics",
    "active": true
  }'
```

### 8. Обновить количество товара на складе
```bash
curl -X PATCH "http://localhost:8080/api/products/1/stock?quantity=10" \
  -H "Content-Type: application/json"
```

### 9. Деактивировать продукт
```bash
curl -X PATCH "http://localhost:8080/api/products/1/deactivate" \
  -H "Content-Type: application/json"
```

## Customers API

### 1. Получить всех клиентов
```bash
curl -X GET "http://localhost:8080/api/customers" \
  -H "Accept: application/json"
```

### 2. Получить клиента по ID
```bash
curl -X GET "http://localhost:8080/api/customers/1" \
  -H "Accept: application/json"
```

### 3. Найти клиента по email
```bash
curl -X GET "http://localhost:8080/api/customers/email/ivan.ivanov@example.com" \
  -H "Accept: application/json"
```

### 4. Зарегистрировать нового клиента
```bash
curl -X POST "http://localhost:8080/api/customers" \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Анна",
    "lastName": "Смирнова",
    "email": "anna.smirnova@example.com",
    "phoneNumber": "+79009876543",
    "address": "ул. Пушкина, д. 15, кв. 20",
    "city": "Москва",
    "postalCode": "105000"
  }'
```

### 5. Обновить данные клиента
```bash
curl -X PUT "http://localhost:8080/api/customers/1" \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Иван",
    "lastName": "Иванов",
    "email": "ivan.ivanov@example.com",
    "phoneNumber": "+79001234567",
    "address": "ул. Новая, д. 20",
    "city": "Москва",
    "postalCode": "101000"
  }'
```

## Orders API

### 1. Получить все заказы
```bash
curl -X GET "http://localhost:8080/api/orders" \
  -H "Accept: application/json"
```

### 2. Получить заказ по ID
```bash
curl -X GET "http://localhost:8080/api/orders/1" \
  -H "Accept: application/json"
```

### 3. Получить заказы клиента
```bash
curl -X GET "http://localhost:8080/api/orders/customer/1" \
  -H "Accept: application/json"
```

### 4. Получить заказы по статусу
```bash
curl -X GET "http://localhost:8080/api/orders/status/PENDING" \
  -H "Accept: application/json"
```

### 5. Создать новый заказ
```bash
curl -X POST "http://localhost:8080/api/orders" \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "paymentMethod": "CREDIT_CARD",
    "notes": "Срочная доставка, позвонить за час",
    "items": [
      {
        "productId": 1,
        "quantity": 2
      },
      {
        "productId": 3,
        "quantity": 1
      }
    ]
  }'
```

### 6. Обновить статус заказа
```bash
curl -X PATCH "http://localhost:8080/api/orders/1/status?status=CONFIRMED" \
  -H "Content-Type: application/json"
```

**Возможные статусы:**
- PENDING - В ожидании
- CONFIRMED - Подтвержден
- PROCESSING - В обработке
- SHIPPED - Отправлен
- DELIVERED - Доставлен
- CANCELLED - Отменен

### 7. Отменить заказ
```bash
curl -X POST "http://localhost:8080/api/orders/1/cancel" \
  -H "Content-Type: application/json"
```

## Cart API (Shopping Cart)

### 1. Получить корзину клиента
```bash
curl -X GET "http://localhost:8080/api/cart/customer/1" \
  -H "Accept: application/json"
```

### 2. Добавить товар в корзину
```bash
curl -X POST "http://localhost:8080/api/cart/customer/1/items" \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 2
  }'
```

### 3. Обновить количество товара в корзине
```bash
curl -X PUT "http://localhost:8080/api/cart/customer/1/items/1" \
  -H "Content-Type: application/json" \
  -d '{
    "quantity": 5
  }'
```

### 4. Удалить товар из корзины
```bash
curl -X DELETE "http://localhost:8080/api/cart/customer/1/items/1" \
  -H "Accept: application/json"
```

### 5. Очистить корзину
```bash
curl -X DELETE "http://localhost:8080/api/cart/customer/1" \
  -H "Accept: application/json"
```

## Способы оплаты (Payment Methods)

- `CASH` - Наличные
- `CREDIT_CARD` - Кредитная карта
- `DEBIT_CARD` - Дебетовая карта
- `ONLINE_BANKING` - Онлайн-банкинг
- `E_WALLET` - Электронный кошелек

## Полезные сценарии использования

### Сценарий 1: Покупка через корзину

```bash
# Шаг 1: Регистрация клиента
CUSTOMER_RESPONSE=$(curl -s -X POST "http://localhost:8080/api/customers" \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Петр",
    "lastName": "Петров",
    "email": "petr.petrov@example.com",
    "phoneNumber": "+79005556677",
    "address": "ул. Ленина, д. 30",
    "city": "Казань",
    "postalCode": "420000"
  }')

CUSTOMER_ID=$(echo $CUSTOMER_RESPONSE | jq -r '.id')
echo "Customer ID: $CUSTOMER_ID"

# Шаг 2: Просмотр каталога
curl -X GET "http://localhost:8080/api/products?activeOnly=true"

# Шаг 3: Добавление товаров в корзину
curl -X POST "http://localhost:8080/api/cart/customer/$CUSTOMER_ID/items" \
  -H "Content-Type: application/json" \
  -d '{"productId": 1, "quantity": 1}'

curl -X POST "http://localhost:8080/api/cart/customer/$CUSTOMER_ID/items" \
  -H "Content-Type: application/json" \
  -d '{"productId": 3, "quantity": 2}'

# Шаг 4: Просмотр корзины
curl -X GET "http://localhost:8080/api/cart/customer/$CUSTOMER_ID"

# Шаг 5: Изменение количества товара
curl -X PUT "http://localhost:8080/api/cart/customer/$CUSTOMER_ID/items/1" \
  -H "Content-Type: application/json" \
  -d '{"quantity": 3}'

# Шаг 6: Создание заказа из корзины
curl -X POST "http://localhost:8080/api/orders" \
  -H "Content-Type: application/json" \
  -d "{
    \"customerId\": $CUSTOMER_ID,
    \"paymentMethod\": \"CREDIT_CARD\",
    \"items\": [
      {\"productId\": 1, \"quantity\": 3},
      {\"productId\": 3, \"quantity\": 2}
    ]
  }"
```

### Сценарий 2: Оформление заказа новым клиентом (прямой способ)

```bash
# Шаг 1: Регистрация клиента
CUSTOMER_RESPONSE=$(curl -s -X POST "http://localhost:8080/api/customers" \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Петр",
    "lastName": "Петров",
    "email": "petr.petrov@example.com",
    "phoneNumber": "+79005556677",
    "address": "ул. Ленина, д. 30",
    "city": "Казань",
    "postalCode": "420000"
  }')

# Извлекаем ID клиента (требует jq)
CUSTOMER_ID=$(echo $CUSTOMER_RESPONSE | jq -r '.id')
echo "Customer ID: $CUSTOMER_ID"

# Шаг 2: Просмотр каталога
curl -X GET "http://localhost:8080/api/products?activeOnly=true"

# Шаг 3: Создание заказа
curl -X POST "http://localhost:8080/api/orders" \
  -H "Content-Type: application/json" \
  -d "{
    \"customerId\": $CUSTOMER_ID,
    \"paymentMethod\": \"CREDIT_CARD\",
    \"items\": [
      {\"productId\": 1, \"quantity\": 1},
      {\"productId\": 3, \"quantity\": 2}
    ]
  }"
```

### Сценарий 3: Поиск и фильтрация товаров

```bash
# Получить все категории
curl -X GET "http://localhost:8080/api/products/categories"

# Получить товары категории Electronics
curl -X GET "http://localhost:8080/api/products/category/Electronics"

# Поиск по ключевому слову
curl -X GET "http://localhost:8080/api/products/search?keyword=наушники"

# Товары с низким остатком (меньше 20 штук)
curl -X GET "http://localhost:8080/api/products/low-stock?threshold=20"
```

### Сценарий 4: Управление заказом

```bash
# Создать заказ
ORDER_ID=1

# Подтвердить заказ
curl -X PATCH "http://localhost:8080/api/orders/$ORDER_ID/status?status=CONFIRMED"

# Перевести в обработку
curl -X PATCH "http://localhost:8080/api/orders/$ORDER_ID/status?status=PROCESSING"

# Отметить как отправленный
curl -X PATCH "http://localhost:8080/api/orders/$ORDER_ID/status?status=SHIPPED"

# Отметить как доставленный
curl -X PATCH "http://localhost:8080/api/orders/$ORDER_ID/status?status=DELIVERED"
```