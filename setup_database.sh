#!/bin/bash

# Скрипт для создания базы данных PostgreSQL для Online Store

echo "========================================="
echo "Online Store - Database Setup Script"
echo "========================================="
echo ""

# Параметры по умолчанию
DB_NAME="online_store"
DB_USER="postgres"
DB_HOST="localhost"
DB_PORT="5432"

echo "Database Configuration:"
echo "  Database Name: $DB_NAME"
echo "  User: $DB_USER"
echo "  Host: $DB_HOST"
echo "  Port: $DB_PORT"
echo ""

read -p "Продолжить с этими настройками? (y/n): " confirm

if [ "$confirm" != "y" ]; then
    echo "Операция отменена."
    exit 0
fi

echo ""
echo "Создание базы данных..."

# Создание базы данных
sudo -u postgres psql << EOF
-- Удаление базы данных, если она уже существует
DROP DATABASE IF EXISTS $DB_NAME;

-- Создание базы данных
CREATE DATABASE $DB_NAME;

-- Соединение к базе данных
\c $DB_NAME

-- Предоставление привелегий при необходимости
-- GRANT ALL PRIVILEGES ON DATABASE $DB_NAME TO $DB_USER;

EOF

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ База данных '$DB_NAME' успешно создана!"
    exit 0
else
    echo ""
    echo "❌ Ошибка создания базы данных!"
    echo "Проверьте установка PostgreSQL и перезапустите скрипт."
    exit 1
fi
