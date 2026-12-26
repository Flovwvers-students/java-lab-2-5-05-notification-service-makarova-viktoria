# Сервис уведомлений

Консольное Java-приложение для демонстрации рассылки уведомлений пользователям по нескольким каналам.

## Возможности

- два типа уведомлений: перенос занятия и напоминание о сроке сдачи;
- три канала: Email, SMS и Push;
- индивидуальные настройки доступных каналов для каждого пользователя;
- проверка контактных данных перед отправкой;
- отдельные статусы результата: `DELIVERED`, `SKIPPED`, `FAILED`;
- независимые отправители каналов и расширяемая архитектура на основе интерфейса `NotificationSender`;
- автоматические проверки основных сценариев без сторонних библиотек.

## Требования

- JDK 17 или новее (используются `record`, `List.of` и `Set.of`).

## Структура проекта

```text
.
├── src/
│   ├── Main.java
│   ├── User.java
│   ├── Notification.java
│   ├── ClassroomChangeNotification.java
│   ├── DeadlineReminderNotification.java
│   ├── DeliveryChannel.java
│   ├── DeliveryStatus.java
│   ├── DeliveryResult.java
│   ├── DeliveryException.java
│   ├── NotificationSender.java
│   ├── EmailSender.java
│   ├── SmsSender.java
│   ├── PushSender.java
│   └── NotificationService.java
├── test/
│   └── NotificationServiceTest.java
├── .gitignore
└── README.md
```

## Сборка и запуск

Из корня репозитория выполните:

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Запуск проверок

```bash
javac -encoding UTF-8 -d out src/*.java test/*.java
java -cp out NotificationServiceTest
```

Ожидаемый результат проверок:

```text
Все проверки пройдены.
```

## Как устроена рассылка

`NotificationService` получает список отправителей и сопоставляет их с каналами. Для каждого пользователя и выбранного канала сервис сначала проверяет пользовательские настройки. Если канал включён, вызывается соответствующий отправитель. Ошибка отсутствующих контактных данных преобразуется в результат `FAILED`, а отключённый канал получает статус `SKIPPED`. Результаты возвращаются вызывающему коду отдельным неизменяемым списком.

Реальная отправка сообщений во внешние почтовые, SMS- или Push-системы не выполняется: каналы демонстрируют проверку адресата и формирование результата доставки.
