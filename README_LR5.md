# Лабораторная №5, вариант 2 «Кинотеатр»

Проект создан как отдельная копия ЛР №4. Папки lab1–lab4 и их Git-история не изменяются.

## Реализовано
- Maven Checkstyle Plugin 3.6.0; правила в checkstyle.xml, основной и тестовый код.
- SLF4J 2.0.17 и Logback 1.5.18; конфигурация src/main/resources/logback.xml.
- TicketService: INFO — покупка сохранена; WARN — занятое или недопустимое место; ERROR — неожиданная ошибка сохранения. Исключения передаются вызывающему коду.
- Вывод Application через Logger вместо System.out.println.
- Консоль и файл logs/cinema.log с ротацией. Логи исключены из Git.
- Восемь тестов: семь исходных и TicketStorageFailureTest, который внедряет хранилище с ошибкой. ERROR при этом ожидаем, сам тест должен пройти.
- Pipeline: автоматический Checkout SCM → Build → Static Analysis → Test → Package. Poll SCM сохранён.
- Публикация результатов JUnit и архивирование успешного JAR.

## Проверка на компьютере
Открой эту папку в VS Code. В терминале:

```powershell
& "D:\Tools\apache-maven-3.10.3\bin\mvn.cmd" clean compile
& "D:\Tools\apache-maven-3.10.3\bin\mvn.cmd" checkstyle:check
& "D:\Tools\apache-maven-3.10.3\bin\mvn.cmd" test
& "D:\Tools\apache-maven-3.10.3\bin\mvn.cmd" package
& "D:\Tools\apache-maven-3.10.3\bin\mvn.cmd" exec:java
```
Если mvn доступен через Path, можно использовать короткие команды.
Ожидается 8 тестов без ошибок. ERROR и стек Storage unavailable в журнале теста — намеренный сценарий ошибки хранилища, проверяется через assertThrows.
Приложение само показывает INFO и WARN; ERROR воспроизводится тестом TicketStorageFailureTest.
Результаты: target/checkstyle-result.xml, target/surefire-reports, target/cinema-lab5-1.0-SNAPSHOT.jar, logs/cinema.log.
Для JAR нужны внешние logging-библиотеки, поэтому демонстрируй запуск через exec:java, а не старой командой java -cp только с JAR.

## Правила Checkstyle
- FileTabCharacter — запрет табуляции.
- LineLength — максимум 120 символов.
- RegexpSinglelineJava — запрет System.out/err.print, println и printf в коде; применять Logger.
- TypeName — имена классов по соглашению.
- MethodName, LocalVariableName — соглашения об именах методов и локальных переменных.
- NeedBraces — фигурные скобки в управляющих конструкциях.
- AvoidStarImport — явные импорты вместо звёздочки.
checkstyle:check — отдельный запуск, не привязан к compile, иначе ошибка останавливала бы Build раньше отдельного этапа Static Analysis.

## Отдельный Git и Jenkins без изменения ЛР №4
В этой папке создан новый локальный Git-репозиторий. Origin намеренно не назначен старому cinema-lab4.
1. Создай на GitHub новый пустой репозиторий cinema-lab5. Не добавляй README или лицензию.
2. В терминале этой папки:
```powershell
git remote add origin https://github.com/Gorenkovaa28/cinema-lab5.git
git push -u origin main
```
3. В Jenkins создай НОВУЮ задачу Pipeline Lab5-Cinema.
4. Definition: Pipeline script from SCM; SCM: Git.
5. URL: https://github.com/Gorenkovaa28/cinema-lab5.git; ветка */main; Script Path Jenkinsfile.
6. Для публичного репозитория Credentials можно оставить пустым.
7. Первый раз нажми Build Now. Дождись SUCCESS и проверь восемь тестов и Static Analysis.
8. Дальнейшие эксперименты — commit/push и ожидание Poll SCM без Build Now.
Не меняй задачу Lab4-Cinema и её origin.

## Эксперимент с нарушением локально и в Jenkins
1. Открой src/main/java/cinema/Application.java.
2. Добавь отдельную строку комментария, начинающуюся //, затем 130 букв A подряд. Java компилируется, бизнес-логика не меняется, но LineLength нарушается.
3. Выполни checkstyle:check. Ожидается ошибка LineLength с файлом и строкой.
4. Выполни git add src/main/java/cinema/Application.java, git commit -m "Demonstrate Checkstyle violation", git push.
5. Не нажимай Build Now. В автоматической сборке Build должен пройти, Static Analysis — упасть, Test и Package — пропуститься.
6. Удали добавленный длинный комментарий. Выполни checkstyle:check, затем git add, git commit -m "Fix Checkstyle violation", git push.
7. Дождись автоматического SUCCESS. Проверь INFO/WARN/ERROR в этапе Test.
8. Сохрани журналы с commit, названием правила, строкой нарушения, FAILURE, пропуском этапов и последующим SUCCESS.

## Состояние проверки при подготовке
XML-конфигурации разобраны, исходники проверены на длину строк. Сравнение SHA-256 подтвердило отсутствие изменений файлов lab1–lab4.
Maven в среде подготовки не смог загрузить плагины и зависимости: доступ к repo.maven.apache.org запрещён (Permission denied: getsockopt). Поэтому прохождение Checkstyle, восьми тестов и упаковки здесь НЕ подтверждено и должно быть проверено командами выше.
Удалённый репозиторий cinema-lab5 и задача Lab5-Cinema ещё не создавались. Эксперименты FAILURE/SUCCESS в Jenkins выполняются после подключения нового репозитория.
