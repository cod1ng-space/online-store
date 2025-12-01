# Архитектура проекта Online Store

## Общая структура

Проект следует многослойной (layered) архитектуре, что обеспечивает:
- Разделение ответственности
- Легкую поддержку и тестирование
- Масштабируемость

```
┌─────────────────────────────────────────┐
│         Presentation Layer              │
│    (REST Controllers + DTOs)            │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│         Service Layer                   │
│      (Business Logic)                   │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│      Repository Layer                   │
│    (Data Access with JPA)               │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│         Database Layer                  │
│         (PostgreSQL)                    │
└─────────────────────────────────────────┘
```

## Слои приложения

### 1. Presentation Layer (Контроллеры)

**Пакет:** `com.store.controller`

**Ответственность:**
- Обработка HTTP запросов
- Валидация входных данных
- Преобразование DTO в JSON и обратно
- Возврат HTTP ответов

**Компоненты:**
- `ProductController` - API для работы с продуктами
- `CustomerController` - API для работы с клиентами
- `OrderController` - API для работы с заказами
- `CartController` - API для работы с корзиной

**Принципы:**
- RESTful подход
- Версионирование API
- Документирование через OpenAPI/Swagger

### 2. Service Layer (Бизнес-логика)

**Пакет:** `com.store.service`

**Ответственность:**
- Реализация бизнес-логики
- Управление транзакциями
- Валидация бизнес-правил
- Оркестрация вызовов репозиториев

**Компоненты:**
- `ProductService` - Логика управления продуктами
- `CustomerService` - Логика управления клиентами
- `OrderService` - Логика обработки заказов
- `CartService` - Логика управления корзиной

**Ключевые бизнес-правила:**
- Проверка наличия товара перед созданием заказа
- Автоматическое обновление остатков
- Валидация переходов статусов заказа
- Предотвращение дублирования клиентов

### 3. Repository Layer (Доступ к данным)

**Пакет:** `com.store.repository`

**Ответственность:**
- CRUD операции
- Пользовательские запросы
- Взаимодействие с базой данных через JPA

**Компоненты:**
- `ProductRepository`
- `CustomerRepository`
- `OrderRepository`
- `OrderItemRepository`
- `CartRepository`
- `CartItemRepository`

### 4. Model Layer (Сущности)

**Пакет:** `com.store.model`

**Ответственность:**
- Представление доменной модели
- Маппинг на таблицы БД
- Определение связей между сущностями

**Компоненты:**
- `Product` - Товар
- `Customer` - Клиент
- `Order` - Заказ
- `OrderItem` - Позиция в заказе
- `Cart` - Корзина
- `CartItem` - Позиция в корзине

## Data Transfer Objects (DTO)

**Пакет:** `com.store.dto`

**Цель:** Отделение внутренней модели от API

**Преимущества:**
- Контроль над тем, какие данные возвращать клиенту
- Возможность разных представлений для разных сценариев
- Предотвращение over-fetching и under-fetching

**Компоненты:**
- `ProductDto`
- `CustomerDto`
- `OrderDto`
- `OrderItemDto`
- `CreateOrderRequest` - специальный DTO для создания заказа
- `AddToCartRequest` - специальный DTO для добавления товара в корзину
- `UpdateCartItemRequest` - специальный DTO для обновления корзины
- `CartDto`
- `CartItemDto`

## Mappers (Преобразователи)

**Пакет:** `com.store.mapper`

**Технология:** MapStruct

**Ответственность:**
- Преобразование Entity ↔ DTO
- Минимизация boilerplate кода
- Оптимизация производительности

## Exception Handling (Обработка ошибок)

**Пакет:** `com.store.exception`

**Компоненты:**

1. **Пользовательские исключения:**
   - `ResourceNotFoundException` - ресурс не найден
   - `DuplicateResourceException` - дублирование
   - `InsufficientStockException` - недостаточно товара
   - `InvalidOrderException` - некорректный заказ

2. **Глобальный обработчик:**
   - `GlobalExceptionHandler` - централизованная обработка
   - Преобразование исключений в HTTP ответы
   - Логирование ошибок

## Конфигурация

**Пакет:** `com.store.config`

**Компоненты:**
- `OpenApiConfig` - конфигурация Swagger/OpenAPI
- `application.yml` - настройки приложения

## Диаграмма взаимодействия компонентов

```
HTTP Request
     │
     ▼
┌─────────────────┐
│  Controller     │ ◄── Validates input (Jakarta Bean Validation)
└────────┬────────┘
         │ calls
         ▼
┌─────────────────┐
│   Service       │ ◄── Business logic & transactions
└────────┬────────┘
         │ uses
         ▼
┌─────────────────┐
│  Repository     │ ◄── Data access (Spring Data JPA)
└────────┬────────┘
         │ queries
         ▼
┌─────────────────┐
│   Database      │
│  (PostgreSQL)   │
└─────────────────┘
```

## Поток данных для создания заказа

```
1. Client sends POST /api/orders with CreateOrderRequest
   │
   ▼
2. OrderController validates request
   │
   ▼
3. OrderController calls OrderService.createOrder()
   │
   ▼
4. OrderService:
   ├── Validates customer exists
   ├── For each item:
   │   ├── Validates product exists
   │   ├── Checks product is active
   │   ├── Checks stock availability
   │   ├── Creates OrderItem
   │   └── Updates product stock
   └── Saves Order with all OrderItems
   │
   ▼
5. OrderRepository persists to database
   │
   ▼
6. OrderMapper converts Order entity to OrderDto
   │
   ▼
7. Controller returns HTTP 201 with OrderDto
```

## Управление транзакциями

```java
@Service
@Transactional(readOnly = true)  // По умолчанию read-only
public class OrderService {
    
    @Transactional  // Переопределяем для записи
    public OrderDto createOrder(CreateOrderRequest request) {
        // Все операции в одной транзакции
        // При ошибке - автоматический rollback
    }
}
```

**Преимущества:**
- Целостность данных
- Атомарность операций
- Автоматический откат при ошибках

## Валидация данных

### Уровень 1: Bean Validation (DTO)

```java
@NotBlank(message = "Product name is required")
@Size(min = 3, max = 100)
private String name;

@NotNull(message = "Price is required")
@DecimalMin(value = "0.01")
private BigDecimal price;
```

### Уровень 2: Business Validation (Service)

```java
if (product.getStockQuantity() < requestedQuantity) {
    throw new InsufficientStockException(...);
}
```

## Миграции базы данных (Flyway)

**Расположение:** `src/main/resources/db/migration/`

**Именование:** `V{version}__{description}.sql`

**Порядок выполнения:**
1. `V1__Create_initial_schema.sql` - создание таблиц
2. `V2__Insert_sample_data.sql` - тестовые данные
3. `V3__Insert_sample_orders.sql` - примеры заказов

**Преимущества:**
- Версионирование схемы БД
- Воспроизводимость окружения
- Автоматическое применение миграций

## Логирование

```java
@Slf4j  // Lombok генерирует logger
public class ProductService {
    
    public ProductDto getProductById(Long id) {
        log.debug("Fetching product with id: {}", id);
        // ...
        log.info("Product retrieved successfully");
    }
}
```

**Уровни логирования:**
- `DEBUG` - детальная информация для отладки
- `INFO` - важные события
- `WARN` - предупреждения
- `ERROR` - ошибки

## Тестирование

### Unit тесты (Service Layer)

```java
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductRepository repository;
    
    @InjectMocks
    private ProductService service;
    
    @Test
    void testGetProductById() {
        // Arrange, Act, Assert
    }
}
```

### Integration тесты (Controller Layer)

```java
@WebMvcTest(ProductController.class)
class ProductControllerTest {
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private ProductService service;
    
    @Test
    void testGetAllProducts() throws Exception {
        mockMvc.perform(get("/api/products"))
            .andExpect(status().isOk());
    }
}
```

## Безопасность (Planned)

Планируемые улучшения:
- Spring Security для аутентификации
- JWT токены для авторизации
- Роли пользователей (ADMIN, CUSTOMER)
- HTTPS для production

## Масштабируемость

Текущая архитектура поддерживает:
- Горизонтальное масштабирование (stateless API)
- Добавление кэширования (Redis)
- Разделение на микросервисы при необходимости
- Асинхронную обработку (очереди сообщений)

## Best Practices применяемые в проекте

1. **SOLID принципы**
   - Single Responsibility
   - Dependency Injection
   - Interface Segregation

2. **Clean Code**
   - Понятные имена
   - Малые методы
   - Комментарии там, где нужны

3. **RESTful conventions**
   - Правильные HTTP методы
   - Статус-коды
   - Структура URL

4. **Error Handling**
   - Централизованная обработка
   - Информативные сообщения
   - Правильные коды ответа

5. **Testing**
   - Unit тесты для бизнес-логики
   - Integration тесты для API
   - Хорошее покрытие кода
