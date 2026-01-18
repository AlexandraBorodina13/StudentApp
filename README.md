# Student Management App

**Мобильное приложение для учета студентов учебного заведения на Android**

[![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://www.android.com/)
[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Room](https://img.shields.io/badge/Room-4285F4?style=for-the-badge&logo=google&logoColor=white)](https://developer.android.com/training/data-storage/room)

Приложение для управления студентами и группами в учебных заведениях. Реализует полный цикл работы с данными: создание, чтение, обновление, удаление и фильтрацию.

### Технологический стек
- **Язык**: Java
- **Минимальная версия Android**: API 24 (Android 7.0)
- **База данных**: SQLite через **Room Persistence Library**
- **Архитектура**: **MVVM** (Model-View-ViewModel)
- **Компоненты**: LiveData, ViewModel, Repository Pattern
- **Интерфейс**: Material Design 3

## Структура базы данных

### Таблица `university_groups`
| Поле | Тип | Описание |
|------|-----|----------|
| `id` | INTEGER PRIMARY KEY AUTOINCREMENT | Уникальный идентификатор |
| `number` | TEXT NOT NULL | Номер группы (например, "ИТ-101") |
| `facultName` | TEXT NOT NULL | Название факультета |

### Таблица `students`
| Поле | Тип | Описание |
|------|-----|----------|
| `id` | INTEGER PRIMARY KEY AUTOINCREMENT | Уникальный идентификатор |
| `firstName` | TEXT NOT NULL | Имя студента |
| `lastName` | TEXT NOT NULL | Фамилия студента |
| `middlName` | TEXT | Отчество (может быть NULL) |
| `birthDate` | TEXT NOT NULL | Дата рождения (формат ГГГГ-ММ-ДД) |
| `groupId` | INTEGER NOT NULL | Внешний ключ к таблице групп |

**Связь**: `FOREIGN KEY(groupId) REFERENCES university_groups(id) ON DELETE RESTRICT`
