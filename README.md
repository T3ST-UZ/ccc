# Автоматизация тестирования API [reqres.in](https://reqres.in/)

<p align="center">
<img alt="reqres.in" src="media/screenshots/reqres.in.png">
</p>

> Test your front-end against a real API

## Содержание

* [Используемый стек](#tools)
* [Примеры автоматизированных тест-кейсов](#cases)
* [Запуск из терминала](#console)
* [Сборка в Jenkins](#jenkins)
* [Allure отчёт](#allure)
* [Интеграция с Allure TestOps](#allure-testops)
* [Интеграция с Jira](#jira)
* [Уведомления в Telegram](#telegram)

____
<a id="tools"></a>

## Используемый стек

<p align="center">
<a href="https://www.java.com/"><img width="6%" title="Java" src="media/logo/Java.svg"></a>
<a href="https://rest-assured.io/"><img src="media/logo/RestAssured.svg" width="50" height="50" alt="RestAssured"/></a>
<a href="https://github.com/allure-framework/allure2"><img width="6%" title="Allure Report" src="media/logo/Allure.svg"></a>
<a href="https://qameta.io/"><img width="5%" title="Allure TestOps" src="media/logo/Allure_TO.svg"></a>
<a href="https://gradle.org/"><img width="6%" title="Gradle" src="media/logo/Gradle.svg"></a>
<a href="https://junit.org/junit5/"><img width="6%" title="JUnit5" src="media/logo/Junit5.svg"></a>
<a href="https://github.com/"><img width="6%" title="GitHub" src="media/logo/GitHub.svg"></a>
<a href="https://www.jenkins.io/"><img width="6%" title="Jenkins" src="media/logo/Jenkins.svg"></a>
<a href="https://web.telegram.org/a/"><img width="6%" title="Telegram" src="media/logo/Telegram.svg"></a>
<a href="https://www.atlassian.com/ru/software/jira/"><img width="5%" title="Jira" src="media/logo/Jira.svg"></a>
<a href="https://www.jetbrains.com/ru-ru/idea/"><img width="5%" title="IntelliJ" src="media/logo/idea.svg"></a>
</p>

Тесты написаны на [Java](https://www.java.com/) с использованием [REST Assured](https://rest-assured.io/).  
Сборщик — [Gradle](https://gradle.org/), фреймворк — [JUnit 5](https://junit.org/junit5/).  
Модели данных — [Lombok](https://projectlombok.org/), конфигурация — [Owner](http://owner.aeonbits.org/).  
Отчёты — [Allure Report](https://docs.qameta.io/allure/).  
Уведомления — [Telegram](https://telegram.org/). Интеграции — [Allure TestOps](https://qameta.io/), [Jira](https://www.atlassian.com/software/jira).

____
<a id="cases"></a>

## Примеры автоматизированных тест-кейсов

____
- :white_check_mark: Тестирование запроса PATCH с обновлением данных Users по полю job/name
- :white_check_mark: Тестирование запроса POST регистрация пользователя с незаполненными email/password
- :white_check_mark: Тестирование запроса POST регистрация пользователя
- :white_check_mark: Тестирование запроса POST создание пользователя с проверкой ответа
- :white_check_mark: Тестирование запроса GET получить пользователя по его id
- :white_check_mark: Тестирование запроса DELETE удаление пользователя
- :white_check_mark: Тестирование запроса GET List Users ?page=2

____
<a id="console"></a>

## Запуск автотестов

Перед первым запуском скопируйте `src/test/resources/auth.properties.example` в `src/test/resources/auth.properties` и укажите `API_KEY` с [app.reqres.in](https://app.reqres.in/api-keys).

***Команда запуска тестов из терминала:***

```
gradle clean test
```

***Запуск с параметрами (как в Jenkins):***

```
gradle clean test -DbaseUri=https://reqres.in -DbasePath=/api -DAPI_KEY=your_key
```

____
<a id="jenkins"></a>

## <img alt="Jenkins" height="25" src="media/logo/Jenkins.svg" width="25"/> [Сборка в Jenkins](https://jenkins.qa.guru/job/41-DEMAZAY-Diplom_API/)

Пайплайн описан в `Jenkinsfile`: тесты запускаются внутри `withAllureUpload`, чтобы результаты уходили в Allure TestOps и джобу можно было стартовать из TestOps. В Jenkins джоба должна быть типа **Pipeline** (Pipeline script from SCM).

Для запуска сборки необходимо перейти в раздел **Собрать с параметрами** и нажать кнопку **Собрать**.

<p align="center">
<a href="https://jenkins.qa.guru/job/41-DEMAZAY-Diplom_API/"><img src="media/screenshots/jenkins.png" alt="Jenkins"/></a>
</p>

После выполнения сборки, в блоке **История сборок** напротив номера сборки появятся значки **Allure Report** и **Allure TestOps**, при клике на которые откроется страница с сформированным html-отчетом и тестовой документацией соответственно.

***Параметры сборки:***
- `API_KEY` — ключ API с [app.reqres.in](https://app.reqres.in/api-keys)
- `BASE_URI` — `https://reqres.in`
- `BASE_PATH` — `/api`

***Команда в Jenkins:***

```
clean test
-DbaseUri=$BASE_URI
-DbasePath=$BASE_PATH
-DAPI_KEY=$API_KEY
-DEMAIL=eve.holt@reqres.in
-DPASSWORD=pistol
```

____
<a id="allure"></a>

## <img src="media/logo/Allure.svg" width="25" height="25" alt="Allure"/> [Allure отчёт](https://jenkins.qa.guru/job/41-DEMAZAY-Diplom_API/2/allure/)

### Пример отчёта о прохождении тестов

<p align="center">
<a href="https://jenkins.qa.guru/job/41-DEMAZAY-Diplom_API/2/allure/"><img title="Allure Overview Dashboard" src="media/screenshots/allure.png"></a>
</p>

После прогона отчёт собирается командой:

```
gradle allureServe
```

В отчёте тесты сгруппированы по `@Epic` / `@Feature` / `@Story`.  
У каждого сценария есть `@DisplayName`, `@Owner` и `@Severity`.  
К шагам прикладываются request/response вложения REST Assured.

____
<a id="allure-testops"></a>

## <img src="media/logo/Allure_TO.svg" width="25" height="25" alt="Allure TestOps"/> Интеграция с [Allure TestOps](https://allure.qa.guru/project/5347/dashboards)

На Dashboard в Allure TestOps видна статистика количества тестов: сколько из них добавлены и проходятся вручную, сколько автоматизированы. Новые тесты, а также результаты прогона приходят по интеграции при каждом запуске сборки.

Запуск тестов из Allure TestOps идёт через Jenkins: в `Jenkinsfile` шаг `withAllureUpload` загружает результаты в проект `5347` и делает джобу доступной для запуска из TestOps. Джоба должна быть типа **Pipeline** (Pipeline script from SCM, скрипт `Jenkinsfile`), в настройках проекта Allure TestOps — интеграция с [Jenkins-джобой](https://jenkins.qa.guru/job/41-DEMAZAY-Diplom_API/). После этого в TestOps можно выбрать тест-кейсы и запустить прогон кнопкой Launch.

### Allure TestOps Dashboard

<p align="center">
<a href="https://allure.qa.guru/project/5347/dashboards"><img title="Allure TestOps Dashboard" src="media/screenshots/testOps.png"></a>
</p>

### Результат выполнения автотеста

<p align="center">
<img title="Test Results in Allure TestOps" src="media/screenshots/allurResults.png">
</p>

____
<a id="jira"></a>

## <img src="media/logo/Jira.svg" width="25" height="25" alt="Jira"/> Интеграция с [Jira](https://jira.qa.guru/browse/MUL-32)

Реализована интеграция Allure TestOps с Jira, в тикете отображается, какие тест-кейсы были написаны в рамках задачи и результат их прогона.

<p align="center">
<a href="https://jira.qa.guru/browse/MUL-32"><img title="Jira" src="media/screenshots/jira.png"></a>
</p>

____
<a id="telegram"></a>

## <img src="media/logo/Telegram.svg" width="25" height="25" alt="Telegram"/> Уведомления в Telegram с использованием бота

После завершения сборки специальный бот, созданный в Telegram, автоматически обрабатывает и отправляет сообщение с отчетом о прогоне тестов.

<p align="center">
<img title="Telegram notification" src="media/screenshots/telegram.jpg">
</p>
