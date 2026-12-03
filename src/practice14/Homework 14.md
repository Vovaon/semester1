# Домашнє завдання до Практичної роботи №14
## Тема: Поглиблена робота з `Map` (`LinkedHashMap`, `TreeMap`, `EnumMap`, `ConcurrentHashMap`), `Generics` та оцінка складності алгоритмів (Big-O Complexity)

> **Предмет:** «Прикладне програмування мовою Java» (ДУІКТ)  
> **Пакет виконання:** `semester1.practice14.homework`

---

## 📌 Загальна інформація та правила виконання

### 🎯 Мета завдання
Закріпити на практичних інженерних, алгоритмічних і творчих задачах роботу з поглибленими реалізаціями інтерфейсу `Map`, узагальненнями (`Generics`) та аналізом асимптотичної складності алгоритмів (Big-O):
- **Спеціалізовані реалізації `Map<K, V>`:** практичний вибір між **`HashMap`** ($O(1)$), **`LinkedHashMap`** (порядок вставки та режим `accessOrder = true` для LRU-кешу через `removeEldestEntry`), **`TreeMap`** (автоматичне сортування ключів, `Collections.reverseOrder()`, навігаційні методи `firstEntry`, `lastEntry`, `subMap` за $O(\log n)$) та **`EnumMap`** (надшвидкий масив за `ordinal()`, порядок оголошення констант `enum`).
- **Безпека та інкапсуляція:** дотримання правил щодо `null`-ключів (перехоплення `NullPointerException` у `EnumMap` та `TreeMap`), захисне копіювання інкапсульованих мап та безпечне видалення записів під час обходу через **`Iterator`** (`Iterator<String>`, `Iterator<Map.Entry<K, V>>`) без `ConcurrentModificationException`.
- **Узагальнення (`Generics`) та ООП:** створення власних параметризованих класів (`LruCache<K, V> extends LinkedHashMap<K, V>`, `LosSantosGarage<K, T extends Vehicle>`) із обмеженнями параметрів типу (*Bounded Type Parameters*) у поєднанні з абстрактними класами та поліморфізмом.
- **Оцінка та оптимізація Big-O складності:** практичне порівняння наївного підходу $O(n^2)$ та оптимізованого $O(n)$ через `HashMap` із підрахунком операцій і заміром часу через `System.nanoTime()`.

---

### ⏰ Дедлайн та обов'язкова здача через GitHub-репозиторій

> [!IMPORTANT]
> - **Спосіб здачі:** Робота здається **виключно через ваш GitHub-репозиторій** (`git add`, `git commit`, `git push`).
> - **Кінцевий термін (Дедлайн):** **до початку наступної пари**.
> - Перед відправкою обов'язково переконайтеся, що всі файли ваших завдань закомічені, запушені на GitHub та компілюються без жодної помилки командою **`mvn clean test-compile`** (або через збірку в IntelliJ IDEA).

#### Покроковий алгоритм відправки ДЗ на GitHub:
1. Реалізуйте обрані завдання у пакеті **`semester1.practice14.homework`**.
2. Запустіть метод `main` кожного виконаного завдання і переконайтеся, що консольний вивід повністю коректний, усі обчислення точні, а програма не падає з неперехопленими винятками.
3. Відкрийте термінал в IntelliJ IDEA (`Alt + F12` / `Option + F12`) та виконайте команди:
   ```bash
   mvn clean test-compile
   git status
   git add src/main/java/semester1/practice14/homework/
   git commit -m "feat(hw14): implement Map implementations, Generics and Big-O optimization homework"
   git push origin main
   ```
   *(Якщо у вашому репозиторії вихідний код лежить у `src/semester1/practice14/homework/` або основна гілка називається `master`, адаптуйте шлях і назву гілки відповідно.)*
4. Перевірте у браузері на GitHub, що всі `.java`-файли з'явилися у репозиторії **до початку наступної пари**, та підготуйте посилання для перевірки викладачем.

---

### ⚖️ Правила оцінювання та вибору завдань

1. **Максимальна оцінка за домашню роботу — 5 балів.**
2. **Обов'язковий мінімум:** виконати **хоча б 1 завдання** на власний вибір та завантажити його у свій GitHub-репозиторій **до початку наступної пари**.
3. **Гнучке сумування балів:**
   - Кожне завдання має свою фіксовану «вартість» у балах (`2`, `3`, `4`, `5`, `5`).
   - Якщо ви розв'язуєте декілька завдань, **бали сумуються** (максимальна підсумкова оцінка в журнал — **5 балів**; додаткові бали слугують «подушкою безпеки» на випадок дрібних недоліків).
4. **Варіанти стратегій виконання:**
   - 🥉 **Базовий рівень (оцінка 2–3):** тільки **Завдання 1** (2 бали) або тільки **Завдання 2** (3 бали).
   - 🥈 **Рівень «Добре» (оцінка 4):** тільки **Завдання 3** (4 бали).
   - 🥇 **Рівень «Відмінно» (оцінка 5):**
     - *Шлях 1 (Експертний):* розв'язати **Завдання 4** (5 балів, Оптимізатор звірки замовлень і оплат $O(n^2) \to O(n)$) **АБО** творче **Завдання 5** (5 балів, **GTA: Лос-Сантос** — узагальнений гараж та центр пограбувань `LosSantosGarage<K, T extends Vehicle>`).
     - *Шлях 2 (Комбінація базових):* **Завдання 1 + Завдання 2** ($2 + 3 = 5$ балів).
     - *Шлях 3 (Комбінація з запасом):* **Завдання 1 + Завдання 3** ($2 + 4 = 6 \to 5$ балів) або **Завдання 2 + Завдання 3** ($3 + 4 = 7 \to 5$ балів).

---

### 📂 Організація класів та пакетів

- **Пакет:** розміщуйте класи у пакеті **`semester1.practice14.homework`**.
- **Окремий клас запуску для кожного завдання:** створіть `.java`-файл із точною назвою з таблиці нижче та власним методом `public static void main(String[] args)`. Допоміжні класи, абстрактні класи, `enum` та узагальнені контейнери можна розміщувати у тому самому файлі поруч із класом запуску (без модифікатора `public`) або в окремих `.java`-файлах того самого пакету.

**Закріплені назви класів для завдань:**

| Завдання | Вартість | Назва класу | Напрямок | Короткий зміст |
|:---:|:---:|:---|:---|:---|
| **Завдання 1** | **2 бали** | `Task1TaskPriorityBoard` | 📋 `EnumMap` + `Iterator` | Дошка задач `EnumMap<Priority, ArrayList<String>>`, `getOrDefault`/ініціалізація, заборона `null`, безпечне очищення виконаних через `Iterator` |
| **Завдання 2** | **3 бали** | `Task2LeaderboardSortedRegistry` | 🏆 `TreeMap` + `HashMap` | Рейтингова таблиця: пошук балів гравця за $O(1)$ у `HashMap`, сортування за спаданням (`Collections.reverseOrder()`) та `subMap` у `TreeMap` за $O(\log n)$, захисна копія |
| **Завдання 3** | **4 бали** | `Task3GenericCacheEngine` | ⚡ `Generics` + `LinkedHashMap` | Власний `LruCache<K, V> extends LinkedHashMap<K, V>` (`accessOrder = true`, `removeEldestEntry`) + поліморфні об'єкти `MediaAsset` (`VideoClip`, `AudioTrack`) |
| **Завдання 4** | **5 балів** | `Task4OrderAnalyticsOptimizer` | 🚀 Big-O ($O(n^2) \to O(n)$) | Звірка замовлень і оплат наївним способом (`List` + вкладені цикли, $O(n^2)$) vs оптимізованим (`HashMap<String, Payment>` за $O(1)$ + підсумок категорій у `HashMap<String, Double>` за $O(n)$) |
| **Завдання 5** | **5 балів** | `Task5GtaGarageAndHeistHub` | 🏎️ **Творче (GTA: Лос-Сантос)** | Узагальнений `LosSantosGarage<K, T extends Vehicle>` на базі двох полів (`LinkedHashMap<K, T>` + `EnumMap`), метод-звіт `getTopSpeedRanking()` (`TreeMap`), поліморфні `SportsCar`/`ArmoredVehicle` та чистка через `Iterator` |

---

## 🧠 5 домашніх завдань на вибір (4 технічні + 1 творче)

---

### Рівень 1: Базовий (2 бали) — Спеціалізована `EnumMap` та безпечний `Iterator`
#### 📝 Завдання 1: Дошка пріоритетів задач на базі `EnumMap<Priority, ArrayList<String>>`

- **Клас для виконання:** `Task1TaskPriorityBoard` (файл `Task1TaskPriorityBoard.java`)
- **Пакет:** `semester1.practice14.homework`
- **Бали за завдання:** **2 бали**
- **Ключові теми:** `EnumMap<Priority, ArrayList<String>>`, природний порядок оголошення констант `enum`, безпечне отримання/ініціалізація списків (`getOrDefault` / `putIfAbsent` / `computeIfAbsent`), заборона `null`-ключів у `EnumMap` (`NullPointerException`), безпечне видалення виконаних задач зі списків через явний **`Iterator<String>`** (`it.remove()`).

**Контекст:** У команді розробників усі робочі задачі поділяються на чотири фіксовані рівні пріоритету: `LOW`, `MEDIUM`, `HIGH`, `CRITICAL`. Замість звичайного `HashMap` для `enum`-ключів значно ефективніше використовувати **`EnumMap`** — вона працює поверх компактного масиву за `ordinal()` за $O(1)$, не має хеш-колізій і завжди зберігає пріоритети в чіткому порядку оголошення `enum`. Частина задач на дошці вже виконана (містить маркер `"[DONE]"`), і їх потрібно безпечно прибрати без виникнення `ConcurrentModificationException`.

```mermaid
flowchart LR
    Enum["enum Priority: LOW, MEDIUM, HIGH, CRITICAL"] --> Board["EnumMap(Priority -> ArrayList of tasks)"]
    Board --> L["LOW: ArrayList (2 задачі)"]
    Board --> M["MEDIUM: ArrayList (2 задачі)"]
    Board --> H["HIGH: ArrayList (2 задачі)"]
    Board --> C["CRITICAL: ArrayList (2 задачі)"]
    L & M & H & C --> Clean["Iterator.remove() для задач з маркером DONE"]
```

**Що необхідно зробити:**
1. **Оголосіть перелічення `enum Priority { LOW, MEDIUM, HIGH, CRITICAL }` та клас дошки задач:**
   - Створіть `EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);`.
   - Ініціалізуйте списки для кожного пріоритету або реалізуйте метод `addTask(Priority priority, String task)`, який безпечно отримує список задач (через `getOrDefault` / ініціалізацію нового `ArrayList<>()` при відсутності ключа) і додає задачу.
   - Передбачте метод `getTasksCount(Priority priority)`, що використовує **`board.getOrDefault(priority, new ArrayList<>()).size()`**.
2. **Додайте 8 задач (по 2 на кожен рівень, із яких 4 мають позначку `"[DONE]"`):**
   - `LOW`: `"Оновити README проєкту"`, `"Очистити старі логи [DONE]"`;
   - `MEDIUM`: `"Додати unit-тести для сервісу"`, `"Налаштувати GitHub Actions [DONE]"`;
   - `HIGH`: `"Оптимізувати SQL-запит"`, `"Виправити баг авторизації [DONE]"`;
   - `CRITICAL`: `"Усунути витік пам'яті на проді"`, `"Відновити резервну копію БД [DONE]"`.
3. **Продемонструйте заборону `null`-ключа в `EnumMap`:**
   - У блоці `try-catch (NullPointerException e)` спробуйте виконати `board.put(null, new ArrayList<>())` і виведіть пояснення, чому `EnumMap` не підтримує `null`-ключі (неможливо викликати `ordinal()`).
4. **Реалізуйте безпечне очищення виконаних задач через `Iterator<String>`:**
   - Напишіть метод `public static int removeCompletedTasks(EnumMap<Priority, ArrayList<String>> board)`, який обходить `board.entrySet()`, для кожного списку отримує явний **`Iterator<String> it = tasks.iterator();`** та за допомогою `while (it.hasNext())` видаляє всі задачі, що містять `"[DONE]"`, викликом **`it.remove()`**.
   - Метод має повернути загальну кількість видалених виконаних задач (`4`) та вивести оновлену дошку.

**Очікуваний результат у консолі:**
```text
================ ДОШКА ПРІОРИТЕТІВ ЗАДАЧ (ENUMMAP + ITERATOR) ================
[1. ПОЧАТКОВИЙ СТАН ДОШКИ (ПОРЯДОК ENUM: LOW -> CRITICAL)]:
  [LOW]      (2 шт.): [Оновити README проєкту, Очистити старі логи [DONE]]
  [MEDIUM]   (2 шт.): [Додати unit-тести для сервісу, Налаштувати GitHub Actions [DONE]]
  [HIGH]     (2 шт.): [Оптимізувати SQL-запит, Виправити баг авторизації [DONE]]
  [CRITICAL] (2 шт.): [Усунути витік пам'яті на проді, Відновити резервну копію БД [DONE]]
  Загальна кількість задач на дошці: 8

[2. ПЕРЕВІРКА ЗАБОРОНИ NULL-КЛЮЧА В ENUMMAP]:
  ❌ Спроба виконати board.put(null, ...):
  ⚡ Перехоплено NullPointerException! EnumMap не дозволяє null-ключі (індексація за enum.ordinal()).

[3. БЕЗПЕЧНЕ ОЧИЩЕННЯ ВИКОНАНИХ ЗАДАЧ ([DONE]) ЧЕРЕЗ ITERATOR.REMOVE()]:
  🗑️ [LOW]      Видалено через Iterator.remove(): Очистити старі логи [DONE]
  🗑️ [MEDIUM]   Видалено через Iterator.remove(): Налаштувати GitHub Actions [DONE]
  🗑️ [HIGH]     Видалено через Iterator.remove(): Виправити баг авторизації [DONE]
  🗑️ [CRITICAL] Видалено через Iterator.remove(): Відновити резервну копію БД [DONE]
  Всього очищено виконаних задач: 4

[4. АКТУАЛЬНИЙ СТАН ДОШКИ ПІСЛЯ ОЧИЩЕННЯ]:
  [LOW]      (1 шт.): [Оновити README проєкту]
  [MEDIUM]   (1 шт.): [Додати unit-тести для сервісу]
  [HIGH]     (1 шт.): [Оптимізувати SQL-запит]
  [CRITICAL] (1 шт.): [Усунути витік пам'яті на проді]
  Залишилося активних задач: 4
===============================================================================
```

---

### Рівень 2: Середній (3 бали) — Комбінація `TreeMap` ($O(\log n)$) та `HashMap` ($O(1)$)
#### 📝 Завдання 2: Рейтингова таблиця гравців (миттєвий пошук + сортований рейтинг + захисна копія)

- **Клас для виконання:** `Task2LeaderboardSortedRegistry` (файл `Task2LeaderboardSortedRegistry.java`)
- **Пакет:** `semester1.practice14.homework`
- **Бали за завдання:** **3 бали**
- **Ключові теми:** поєднання **`HashMap<String, Integer>`** (пошук балів гравця за нікнеймом за $O(1)$) та **`TreeMap<Integer, String>`** із компаратором **`Collections.reverseOrder()`** (відсортований рейтинг за спаданням за $O(\log n)$), синхронне оновлення обох структур, навігаційні методи `firstEntry()`, `lastEntry()`, `subMap(...)`, перевірка заборони `null`-ключа в `TreeMap` та захисне копіювання.

**Контекст:** В онлайн-турнірі ігровому серверу потрібно одночасно виконувати дві операції: (1) миттєво дізнаватися поточний рахунок будь-якого гравця за його нікнеймом ($O(1)$) і (2) відображати відсортовану таблицю лідерів від найбільшого бала до найменшого та робити вибірки гравців у певному діапазоні рейтингу ($O(\log n)$). Одна мапа не вирішує обидві задачі оптимально, тому в реальних системах комбінують **`HashMap`** + **`TreeMap`**!

```mermaid
flowchart TB
    Registry["Клас LeaderboardRegistry"]
    Registry --> HM["HashMap(String -> Integer): пошук балів за ніком за O(1)"]
    Registry --> TM["TreeMap(Integer -> String, reverseOrder): рейтинг за спаданням за O(log n)"]
    HM --> Lookup["getScore('NovaStar') -> 2100 за O(1)"]
    TM --> Nav["firstEntry() / lastEntry() / subMap(2300, 1800) за O(log n)"]
    HM --> Copy["getScoresSnapshot() -> захисна копія new HashMap<>(...)"]
```

**Що необхідно зробити:**
1. **Створіть клас `LeaderboardRegistry` з двома інкапсульованими `private final` мапами:**
   - `private final Map<String, Integer> playerScores = new HashMap<>();`
   - `private final NavigableMap<Integer, String> rankedPlayers = new TreeMap<>(Collections.reverseOrder());`
2. **Реалізуйте ключові методи реєстру:**
   - **`public void registerOrUpdatePlayer(String nickname, int newScore)`**:
     - перевіряє, що `nickname != null` і не порожній;
     - якщо гравець вже був у `playerScores`, бере його старий бал `oldScore` і **видаляє старий запис `rankedPlayers.remove(oldScore)`**, щоб у `TreeMap` не залишалося «привидів» зі старим рейтингом;
     - записує актуальні дані в обидві мапи (`playerScores.put(nickname, newScore)` та `rankedPlayers.put(newScore, nickname)`).
   - **`public int getScore(String nickname)`** — миттєвий пошук за $O(1)$ через `playerScores.getOrDefault(nickname, -1)`.
   - **`public void printTopPlayers(int limit)`** — виводить перших `limit` лідерів із `rankedPlayers` (уже відсортованих за спаданням!).
   - **`public Map<Integer, String> getPlayersInScoreRange(int maxScore, int minScore)`** — повертає захисну копію діапазону **`rankedPlayers.subMap(maxScore, true, minScore, true)`** *(зверніть увагу: через `Collections.reverseOrder()` перший аргумент `maxScore` має бути більшим за `minScore`!)*.
   - **`public Map<String, Integer> getScoresSnapshot()`** — повертає **захисну копію** `new HashMap<>(playerScores)`, щоб зовнішній код не зміг підробити бали напряму.
3. **У `Task2LeaderboardSortedRegistry.main` проведіть повне тестування:**
   - Додайте 6 гравців: `"CyberWolf" (1450)`, `"NovaStar" (2100)`, `"ByteNinja" (1820)`, `"PixelQueen" (2480)`, `"ShadowFox" (1290)`, `"IronByte" (1960)`.
   - Оновіть рахунок гравця `"ByteNinja"` з `1820` до `2220` (`+400` балів) і переконайтеся, що старий ключ `1820` зник із `TreeMap`, а `"ByteNinja"` піднявся на 2-ге місце!
   - Перевірте `O(1)` пошук (`getScore("NovaStar")` та `getScore("GhostPlayer")`), виведіть `firstEntry()`, `lastEntry()`, Top-3 лідерів та діапазон `[2300 .. 1800]`.
   - У `try-catch (NullPointerException)` покажіть заборону `null`-ключа у `TreeMap`.
   - Перевірте **захисну копію**: додайте `"HACKER" -> 99999` у мапу з `getScoresSnapshot()` і доведіть, що в оригінальному реєстрі `getScore("HACKER")` дорівнює `-1` і розмір реєстру лишився `6`.

**Очікуваний результат у консолі:**
```text
================ РЕЙТИНГОВА ТАБЛИЦЯ ГРАВЦІВ (HASHMAP + TREEMAP) ================
[1. РЕЄСТРАЦІЯ 6 ГРАВЦІВ ТА ОНОВЛЕННЯ РАХУНКУ]:
  Додано 6 гравців у HashMap (O(1)) та TreeMap з reverseOrder (O(log n)).
  ⬆️ Оновлено рахунок гравця 'ByteNinja': 1820 -> 2220 (старий ключ 1820 видалено з TreeMap)

[2. МИТТЄВИЙ ПОШУК БАЛІВ ЗА НІКНЕЙМОМ (HASHMAP, O(1))]:
  Бали гравця 'NovaStar':    2100
  Бали гравця 'GhostPlayer': -1 (гравця не знайдено)

[3. ВІДСОРТОВАНИЙ РЕЙТИНГ ТА НАВІГАЦІЯ (TREEMAP, O(log n))]:
  Повний рейтинг за спаданням (6 гравців):
    #1 | PixelQueen — 2480 балів
    #2 | ByteNinja  — 2220 балів
    #3 | NovaStar   — 2100 балів
    #4 | IronByte   — 1960 балів
    #5 | CyberWolf  — 1450 балів
    #6 | ShadowFox  — 1290 балів
  🏆 Лідер турніру (firstEntry):    PixelQueen (2480)
  📉 Останнє місце (lastEntry):     ShadowFox (1290)
  🎯 ТОП-3 гравців:                 [PixelQueen=2480, ByteNinja=2220, NovaStar=2100]
  📊 Діапазон балів [2300 .. 1800] (subMap): {2220=ByteNinja, 2100=NovaStar, 1960=IronByte} (3 гравці)

[4. ПЕРЕВІРКА NULL-КЛЮЧА В TREEMAP ТА ЗАХИСНОЇ КОПІЇ]:
  ⚡ Спроба treeMap.put(null, "Test") перехоплена -> NullPointerException!
  🛡️ Спроба злому через getScoresSnapshot().put("HACKER", 99999)...
  Чи з'явився 'HACKER' у реєстрі? getScore("HACKER") = -1 | Реальний розмір реєстру: 6 (Захисна копія працює!)
================================================================================
```

---

### Рівень 3: Поглиблений (4 бали) — Власний `Generics` LRU-кеш на базі `LinkedHashMap` + Поліморфізм
#### 📝 Завдання 3: Узагальнений рушій LRU-кешу (`LruCache<K, V>`) для поліморфних медіафайлів

- **Клас для виконання:** `Task3GenericCacheEngine` (файл `Task3GenericCacheEngine.java`)
- **Пакет:** `semester1.practice14.homework`
- **Бали за завдання:** **4 бали**
- **Ключові теми:** власний узагальнений клас **`LruCache<K, V> extends LinkedHashMap<K, V>`**, конструктор `super(maxCapacity, 0.75f, true)` (**`accessOrder = true`**), перевизначення **`removeEldestEntry(Map.Entry<K, V> eldest)`**, облік метрик (`hits`, `misses`, `evictions`, `hitRate`), поліморфна ієрархія **`abstract class MediaAsset`** (`VideoClip`, `AudioTrack`).

**Контекст:** Стримінгові платформи (YouTube, Spotify, Netflix) не можуть тримати всі терабайти медіафайлів в оперативній пам'яті одночасно. Замість цього вони використовують **LRU-кеш (*Least Recently Used*)** фіксованого розміру: щойно кеш переповнюється, автоматично витісняється той об'єкт, до якого **найдовше не зверталися**. У Java `LinkedHashMap` у режимі `accessOrder = true` дозволяє реалізувати повноцінний $O(1)$ LRU-кеш елегантно й типобезпечно за допомогою `Generics`!

```mermaid
classDiagram
    class LinkedHashMap~K, V~ {
        #removeEldestEntry(Entry eldest) boolean
    }
    class LruCache~K, V~ {
        -final int maxCapacity
        -int hits
        -int misses
        -int evictions
        +LruCache(int maxCapacity)
        +fetch(K key) V
        +getHitRate() double
        #removeEldestEntry(Entry eldest) boolean
    }
    class MediaAsset {
        <<abstract>>
        -final String assetId
        -final String title
        -final double sizeMb
        +getAssetId() String
        +getTitle() String
        +getSizeMb() double
        +getMediaType()* String
        +getPlaybackInfo()* String
    }
    class VideoClip {
        -final String resolution
        -final int durationSec
        +getMediaType() String
        +getPlaybackInfo() String
    }
    class AudioTrack {
        -final int bitrateKbps
        -final String artist
        +getMediaType() String
        +getPlaybackInfo() String
    }

    LinkedHashMap~K, V~ <|-- LruCache~K, V~ : extends
    MediaAsset <|-- VideoClip : extends
    MediaAsset <|-- AudioTrack : extends
    LruCache~K, V~ o-- MediaAsset : кешує поліморфно (V = MediaAsset)
```

**Що необхідно зробити:**
1. **Створіть поліморфну ієрархію медіафайлів:**
   - **`abstract class MediaAsset`**: приватні `final` поля `assetId`, `title`, `sizeMb`, геттери та абстрактні методи `public abstract String getMediaType();` і `public abstract String getPlaybackInfo();`.
   - **`class VideoClip extends MediaAsset`**: додаткові `final` поля `resolution` (наприклад, `"1080p"`, `"4K"`) та `durationSec`.
   - **`class AudioTrack extends MediaAsset`**: додаткові `final` поля `bitrateKbps` (наприклад, `320`, `192`) та `artist`.
2. **Створіть узагальнений клас `LruCache<K, V> extends LinkedHashMap<K, V>`:**
   - Поля: `private final int maxCapacity;`, лічильники `private int hits = 0;`, `private int misses = 0;`, `private int evictions = 0;`.
   - Конструктор `public LruCache(int maxCapacity)`: перевіряє `maxCapacity > 0` та викликає **`super(maxCapacity, 0.75f, true)`** (останній аргумент `true` вмикає режим `accessOrder`!).
   - Перевизначте **`@Override protected boolean removeEldestEntry(Map.Entry<K, V> eldest)`**:
     - якщо `size() > maxCapacity`, збільшує `evictions++`, логує витіснений запис у консоль і повертає `true` (інакше `false`).
   - Додайте метод **`public V fetch(K key)`**: викликає `super.get(key)` (що автоматично переміщує знайдений елемент у кінець як найсвіжіший!), якщо знайдено — збільшує `hits++`, інакше `misses++`, та повертає значення.
   - Додайте метод **`public double getHitRate()`**, що повертає `(hits + misses == 0) ? 0.0 : (hits * 100.0) / (hits + misses)`.
3. **У `Task3GenericCacheEngine.main` відтворіть точний сценарій LRU-витіснення (`maxCapacity = 3`):**
   - Створіть `LruCache<String, MediaAsset> mediaCache = new LruCache<>(3);`.
   - Додайте 3 файли:
     - `VID-01`: `VideoClip("VID-01", "Java Generics Lecture", 420.5, "1080p", 2700)`
     - `AUD-01`: `AudioTrack("AUD-01", "Lo-Fi Coding Beats", 18.4, 320, "SynthWave Studio")`
     - `VID-02`: `VideoClip("VID-02", "Big-O Visualization", 315.0, "4K", 1450)`
   - Викличте `mediaCache.fetch("VID-01")` (**HIT #1** — тепер `VID-01` найсвіжіший, а `AUD-01` став найстарішим!).
   - Викличте `mediaCache.fetch("UNKNOWN")` (**MISS #1**).
   - Додайте `AUD-02`: `AudioTrack("AUD-02", "Tech Podcast Ep.14", 45.6, 192, "DevTalk UA")` $\implies$ має витіснитися **`AUD-01`**!
   - Викличте `mediaCache.fetch("VID-02")` (**HIT #2** — тепер `VID-01` найстаріший!).
   - Додайте `VID-03`: `VideoClip("VID-03", "Map Internals Deep Dive", 510.0, "1080p", 3120)` $\implies$ має витіснитися **`VID-01`**!
   - Поліморфно виведіть залишок кешу (від найстарішого до найсвіжішого), сумарний обсяг кешованих медіафайлів у МБ (`870.6` МБ) та метрики (`Hits`, `Misses`, `Hit Rate`, `Evictions`).

**Очікуваний результат у консолі:**
```text
================ УЗАГАЛЬНЕНИЙ LRU-КЕШ МЕДІАФАЙЛІВ (GENERICS + LINKEDHASHMAP) ================
[1. ПОЧАТКОВЕ НАПОВНЕННЯ КЕШУ (maxCapacity = 3, accessOrder = true)]:
  + Додано VID-01, AUD-01, VID-02
  Порядок ключів (від найстарішого LRU до найсвіжішого MRU): [VID-01, AUD-01, VID-02]

[2. ЗВЕРНЕННЯ ДО КЕШУ ТА АВТОМАТИЧНЕ LRU-ВИТІСНЕННЯ]:
  ✅ [HIT]  fetch('VID-01') -> [VIDEO] Java Generics Lecture (1080p, 2700 сек, 420.5 МБ)
     Новий порядок (VID-01 перемістився в MRU): [AUD-01, VID-02, VID-01]
  ❌ [MISS] fetch('UNKNOWN') -> null (файл відсутній у кеші)
  + Додавання AUD-02 ('Tech Podcast Ep.14')...
  ♻️ [EVICT #1] Кеш переповнено (> 3)! Витіснено найдавніший елемент: AUD-01 (Lo-Fi Coding Beats)
     Новий порядок: [VID-02, VID-01, AUD-02]
  ✅ [HIT]  fetch('VID-02') -> [VIDEO] Big-O Visualization (4K, 1450 сек, 315.0 МБ)
     Новий порядок (VID-02 перемістився в MRU): [VID-01, AUD-02, VID-02]
  + Додавання VID-03 ('Map Internals Deep Dive')...
  ♻️ [EVICT #2] Кеш переповнено (> 3)! Витіснено найдавніший елемент: VID-01 (Java Generics Lecture)
     Новий порядок: [AUD-02, VID-02, VID-03]

[3. ФІНАЛЬНИЙ СТАН КЕШУ ТА ПОЛІМОРФНИЙ ЗВІТ]:
  1. [AUDIO] AUD-02 | Tech Podcast Ep.14      | Виконавець: DevTalk UA, 192 kbps | 45.6 МБ
  2. [VIDEO] VID-02 | Big-O Visualization     | Якість: 4K, 1450 сек             | 315.0 МБ
  3. [VIDEO] VID-03 | Map Internals Deep Dive | Якість: 1080p, 3120 сек          | 510.0 МБ
  Загальний обсяг активного кешу: 870.6 МБ (3 / 3 слотів)
  Метрики продуктивності: Hits = 2 | Misses = 1 | Hit Rate = 66.67% | Evictions = 2
=============================================================================================
```

---

### Рівень 4: Експертний (5 балів) — Оптимізація Big-O складності ($O(n^2) \to O(n)$)
#### 📝 Завдання 4: Оптимізатор звірки замовлень і оплат ($O(n^2)$ проти $O(n)$ через `HashMap`)

- **Клас для виконання:** `Task4OrderAnalyticsOptimizer` (файл `Task4OrderAnalyticsOptimizer.java`)
- **Пакет:** `semester1.practice14.homework`
- **Бали за завдання:** **5 балів**
- **Ключові теми:** практична оптимізація Big-O з **$O(n^2)$** до **$O(n)$**, індексація даних у **`HashMap<String, Payment>`** для миттєвої звірки за $O(1)$, агрегація сум підтверджених оплат за категоріями у **`HashMap<String, Double>`** (через `merge`) за загальний лінійний час $O(n)$, підрахунок кількості ітерацій/порівнянь та заміри часу виконання через **`System.nanoTime()`**.

**Контекст:** В e-commerce системі наприкінці дня надходять два масиви даних по $10\,000$ записів: список замовлень (`List<Order>`) та список банківських оплат (`List<Payment>`), причому оплати приходять у зворотному або перемішаному порядку, частина замовлень ще не оплачена, а в деяких сума оплати не збігається з сумою замовлення. Попередній розробник реалізував звірку вкладеними циклами по списках ($O(n^2)$), через що нічний звіт «зависає» на великих обсягах. Ваше завдання — реалізувати **обидва підходи** (наївний $O(n^2)$ та оптимізований $O(n)$ через `HashMap`), довести їхню повну еквівалентність за результатами, вивести порівняльну таблицю ітерацій і часу та показати суму підтверджених оплат за категоріями.

```mermaid
flowchart LR
    Data["10 000 замовлень + 9 900 оплат (у зворотному порядку)"]
    Data --> Naive["Спосіб 1: List + вкладені цикли (O(n²), 49 999 950 порівнянь)"]
    Data --> Fast["Спосіб 2: HashMap(orderId -> Payment) за O(1) + 1 прохід (O(n), 19 900 операцій)"]
    Naive --> Verify["Верифікація: 9 850 сплачено, 100 неоплачено, 50 розбіжностей"]
    Fast --> Verify
    Fast --> Report["Підсумок оплат за категоріями у HashMap(String -> Double) за O(n)"]
```

**Що необхідно зробити:**
1. **Створіть моделі даних (immutable-класи або `record`):**
   - `Order(String orderId, String category, double amount)`
   - `Payment(String orderId, double paidAmount)`
   - `ReconciliationResult(int matchedCount, int unpaidCount, int mismatchCount, long operationsCount, double elapsedMs, Map<String, Double> revenueByCategory)`
2. **Згенеруйте детермінований набір із `10_000` замовлень (`i = 1 .. 10_000`) та `9_900` оплат:**
   - Категорія визначається за `i % 4`: `0 -> "Books"` (`100.0` грн), `1 -> "Electronics"` (`150.0` грн), `2 -> "Gaming"` (`200.0` грн), `3 -> "Home"` (`250.0` грн).
   - Формат ідентифікатора: `String.format("ORD-%05d", i)`.
   - Правила генерації оплат (щоб жодна умова не накладалася на іншу):
     - якщо `i % 100 == 0` — оплата відсутня (**рівно `100` неоплачених замовлень**);
     - інакше, якщо `i % 200 == 55` — створюється оплата із заниженою сумою `amount - 10.0` (**рівно `50` замовлень із розбіжністю суми**);
     - в усіх інших випадках — повна точна оплата `amount` (**рівно `9_850` підтверджених замовлень**).
   - Розверніть список оплат (`Collections.reverse(payments)`), щоб імітувати реальний невідсортований банківський реєстр!
3. **Реалізуйте Спосіб 1 — наївна звірка `reconcileNaiveO2(List<Order> orders, List<Payment> payments)`:**
   - Зовнішній цикл по `orders`, внутрішній цикл по `payments` (із `break` після знаходження збігу `payment.orderId().equals(order.orderId())`).
   - Підраховуйте кожну перевірку у лічильнику `long operationsCount` та засікайте час через `System.nanoTime()`.
   - Класифікуйте кожне замовлення (`matched` / `unpaid` / `mismatch`), а для підтверджених (`matched`) додавайте суму до **`Map<String, Double> revenueByCategory = new HashMap<>()`** через **`merge(order.category(), order.amount(), Double::sum)`**.
4. **Реалізуйте Спосіб 2 — оптимізована звірка `reconcileFastON(List<Order> orders, List<Payment> payments)`:**
   - За один прохід по `payments` побудуйте індекс **`Map<String, Payment> paymentIndex = new HashMap<>(payments.size() * 2);`** (`operationsCount++` на кожен `put`).
   - За один прохід по `orders` шукайте оплату за **$O(1)$** через `paymentIndex.get(order.orderId())` (`operationsCount++` на кожен `get`), класифікуйте результат і підсумовуйте підтверджені оплати за категоріями у **`HashMap<String, Double>`** (загальна складність усього алгоритму — чисті **$O(n)$**!).
5. **У `Task4OrderAnalyticsOptimizer.main` порівняйте обидва методи:**
   - Перевірте, що `matchedCount` (`9850`), `unpaidCount` (`100`), `mismatchCount` (`50`) і `revenueByCategory` **повністю збігаються** між двома способами!
   - Виведіть порівняльну таблицю кількості ітерацій/порівнянь (`49 999 950` проти `19 900` — зменшення у `2512.56` раза!) та часу виконання в мілісекундах, а також фінальну суму підтверджених оплат по кожній категорії з `HashMap<String, Double>`.

**Очікуваний результат у консолі:**
```text
================ ОПТИМІЗАТОР ЗВІРКИ ЗАМОВЛЕНЬ І ОПЛАТ (O(n^2) vs O(n)) ================
Згенеровано набір даних: 10 000 замовлень | 9 900 банківських оплат (у зворотному порядку)

[1. СПОСІБ 1 — НАЇВНИЙ ПІДХІД (LIST + ВКЛАДЕНІ ЦИКЛИ, O(n^2))]:
  Підтверджено (matched): 9 850 | Неоплачено (unpaid): 100 | Розбіжність суми (mismatch): 50
  Кількість ітерацій/порівнянь: 49 999 950
  Час виконання: 642.85 мс

[2. СПОСІБ 2 — ОПТИМІЗОВАНИЙ ПІДХІД (ІНДЕКС HASHMAP, O(n))]:
  Підтверджено (matched): 9 850 | Неоплачено (unpaid): 100 | Розбіжність суми (mismatch): 50
  Кількість операцій (9 900 put + 10 000 get): 19 900
  Час виконання: 3.12 мс

[3. ПОРІВНЯЛЬНА ТАБЛИЦЯ ПРОДУКТИВНОСТІ ТА ВЕРИФІКАЦІЯ]:
  +--------------------------+-----------+----------------+---------------+
  | Підхід                   | Складність| Операції       | Час (мс)      |
  +--------------------------+-----------+----------------+---------------+
  | Наївний (List, 2 цикли)  | O(n^2)    |     49 999 950 |        642.85 |
  | Оптимізований (HashMap)  | O(n)      |         19 900 |          3.12 |
  +--------------------------+-----------+----------------+---------------+
  Ідентичність результатів обох алгоритмів: TRUE (9850 / 100 / 50)
  Скорочення кількості операцій: у 2512.56 раза | Прискорення часу: у ~206.04 раза

[4. ФІНАЛЬНА СУМА ПІДТВЕРДЖЕНИХ ОПЛАТ ЗА КАТЕГОРІЯМИ (HASHMAP<STRING, DOUBLE>, O(n))]:
  - Electronics :   375 000.00 грн (2 500 оплачених замовлень)
  - Books       :   240 000.00 грн (2 400 оплачених замовлень)
  - Home        :   612 500.00 грн (2 450 оплачених замовлень)
  - Gaming      :   500 000.00 грн (2 500 оплачених замовлень)
  ------------------------------------------------------------------
  РАЗОМ підтверджена виручка: 1 727 500.00 грн (9 850 замовлень)
========================================================================================
```
*(Примітка: конкретний час у мілісекундах і порядок виведення категорій у `HashMap` залежать від вашого процесора та хеш-кодів, проте кількість операцій `49 999 950` проти `19 900` та всі суми по категоріях мають збігатися точно!)*

---

### Рівень 5: Творчий (5 балів) — GTA: Лос-Сантос!
#### 🏎️ Завдання 5: «GTA: Лос-Сантос — Узагальнений гараж `LosSantosGarage<K, T extends Vehicle>` та центр планування пограбувань»

- **Клас для виконання:** `Task5GtaGarageAndHeistHub` (файл `Task5GtaGarageAndHeistHub.java`)
- **Пакет:** `semester1.practice14.homework`
- **Бали за завдання:** **5 балів**
- **Ключові теми:** власний узагальнений контейнер **`LosSantosGarage<K, T extends Vehicle>`** із обмеженим параметром типу (*Bounded Type Parameter*), чистий стан із **двох основних `Map`** (**`LinkedHashMap<K, T> vehiclesByPlate`** + **`EnumMap<District, ArrayList<K>> districtSafehouses`** або `EnumMap<District, Integer> vehicleCountByDistrict`), динамічний метод-звіт **`TreeMap<Integer, String> getTopSpeedRanking()`** (`Collections.reverseOrder()`) без зайвої ручної синхронізації, поліморфна ієрархія **`abstract class Vehicle`** (`SportsCar`, `ArmoredVehicle`), турбо-тюнінг та безпечна конфіскація авто через **`Iterator<Map.Entry<K, T>>`** (`it.remove()`).

> [!TIP]
> **Творча свобода сетингу:**
> За замовчуванням завдання виконане у стилі **GTA V / GTA Online (Лос-Сантос: автопарк, райони схованок, Los Santos Customs, гонитви LSPD)**.
> Ви можете вільно адаптувати сюжет і назви під іншу улюблену гру чи всесвіт, **зберігши повну технічну архітектуру** (`abstract class` + 2 підкласи + узагальнений контейнер `<K, T extends Base>` із двома полями `LinkedHashMap` + `EnumMap`, динамічним методом-звітом `TreeMap` та `Iterator.remove()`):
> - 🏁 **Need for Speed / Forza Horizon:** автопарк вуличного гонщика, зони карти, рейтинг швидкості та списання пошкоджених болідів;
> - ☢️ **S.T.A.L.K.E.R.:** схрон сталкера в локаціях Зони (`CORDON`, `ROSTOK`, `PRIPYAT`, `ZATON`), рейтинг артефактів/спорядження та чистка зіпсованого;
> - 🌆 **Cyberpunk 2077:** гараж і автопарк найманця в районах Найт-Сіті (`WATSON`, `WESTBROOK`, `HEYWOOD`, `PACIFICA`).

```mermaid
classDiagram
    class District {
        <<enumeration>>
        VINEWOOD
        DOWNTOWN
        DEL_PERRO
        GROVE_STREET
    }
    class Vehicle {
        <<abstract>>
        -final String licensePlate
        -final String model
        -final double basePrice
        -final int topSpeed
        -int durability
        -boolean wanted
        +getVehicleClass()* String
        +getEffectiveTopSpeed()* int
        +calculateMarketValue()* double
    }
    class SportsCar {
        -int turboBonus
        +installTurboUpgrade(int extraSpeed) void
        +getVehicleClass() String
        +getEffectiveTopSpeed() int
        +calculateMarketValue() double
    }
    class ArmoredVehicle {
        -final int armorLevel
        +getVehicleClass() String
        +getEffectiveTopSpeed() int
        +calculateMarketValue() double
    }
    class LosSantosGarage~K,T~ {
        -final LinkedHashMap~K,T~ vehiclesByPlate
        -final EnumMap~District,List~ districtSafehouses
        +parkVehicle(K key, T vehicle, District district) void
        +findByPlate(K key) T
        +upgradeSportsCarTurbo(K key, int extraBonus) boolean
        +confiscateDestroyedOrWanted() int
        +getTopSpeedRanking() TreeMap~Integer,String~
        +calculateTotalFleetValue() double
        +getVehiclesSnapshot() Map~K,T~
    }

    Vehicle <|-- SportsCar : extends
    Vehicle <|-- ArmoredVehicle : extends
    LosSantosGarage~K,T~ o-- Vehicle : T extends Vehicle
    LosSantosGarage~K,T~ --> District : облік у EnumMap
```

**Контекст:** У Лос-Сантосі команда планує серію масштабних пограбувань і вуличних перегонів. Щоб архітектура була чистою і без зайвого дублювання даних, **Хаб автопарку (`LosSantosGarage<K, T extends Vehicle>`)** зберігає у своєму стані лише **дві основні колекції `Map`**:
1. **`LinkedHashMap<K, T> vehiclesByPlate`** — зберігає всі припарковані машини за унікальним номерним знаком за **$O(1)$**, зберігаючи точний порядок паркування у гаражі.
2. **`EnumMap<District, ArrayList<K>> districtSafehouses`** *(допускається також спрощений лічильник `EnumMap<District, Integer> vehicleCountByDistrict`)* — веде облік транспорту в чотирьох районах міста: `VINEWOOD`, `DOWNTOWN`, `DEL_PERRO`, `GROVE_STREET`.

А відсортований рейтинг машин для вуличних перегонів формується динамічно через **метод-звіт `TreeMap<Integer, String> getTopSpeedRanking()`** (із `Collections.reverseOrder()`): він будує свіжу таблицю швидкостей із поточних машин у `vehiclesByPlate`, завдяки чому після турбо-тюнінгу або конфіскації авто вам **не потрібно вручну синхронізувати третю мапу**!

**Що необхідно зробити:**
1. **Створіть `enum District { VINEWOOD, DOWNTOWN, DEL_PERRO, GROVE_STREET }` та поліморфну ієрархію `Vehicle`:**
   - **`abstract class Vehicle`**:
     - Приватні поля: `final String licensePlate`, `final String model`, `final double basePrice`, `final int topSpeed`, `int durability` (`0..100`), `boolean wanted`.
     - Геттери та абстрактні методи: `getVehicleClass()`, `getEffectiveTopSpeed()`, `calculateMarketValue()`.
   - **`class SportsCar extends Vehicle`**:
     - Поле `private int turboBonus` (бонус до швидкості у км/год) + метод `public void installTurboUpgrade(int extraSpeed)`.
     - `getEffectiveTopSpeed()` повертає `getTopSpeed() + turboBonus`.
     - `calculateMarketValue()` повертає `getBasePrice() + turboBonus * 1500.0`.
   - **`class ArmoredVehicle extends Vehicle`**:
     - Поле `private final int armorLevel` (рівень броні `1..5`).
     - `getEffectiveTopSpeed()` повертає `getTopSpeed()`.
     - `calculateMarketValue()` повертає `getBasePrice() + armorLevel * 45000.0`.
2. **Створіть узагальнений контейнер `LosSantosGarage<K, T extends Vehicle>` із двома полями `Map`:**
   - Поля стану:
     - `private final LinkedHashMap<K, T> vehiclesByPlate = new LinkedHashMap<>();`
     - `private final EnumMap<District, ArrayList<K>> districtSafehouses = new EnumMap<>(District.class);` *(у конструкторі проініціалізувати порожніми `ArrayList<>()` для всіх `District.values()`; альтернативно можна зберігати `EnumMap<District, Integer> vehicleCountByDistrict` із початковими нулями)*.
   - Реалізуйте методи:
     - **`public void parkVehicle(K plateKey, T vehicle, District district)`**: перевіряє аргументи на `null`, додає авто в `vehiclesByPlate` та фіксує його у відповідному районі `districtSafehouses` (або інкрементує лічильник у `vehicleCountByDistrict`).
     - **`public T findByPlate(K plateKey)`**: миттєвий пошук авто у `vehiclesByPlate` за $O(1)$.
     - **`public boolean upgradeSportsCarTurbo(K plateKey, int extraSpeed)`**: знаходить авто за `plateKey` за $O(1)$, перевіряє через **`instanceof SportsCar sc`** і викликає `sc.installTurboUpgrade(extraSpeed)` — без жодної ручної синхронізації додаткових структур!
     - **`public TreeMap<Integer, String> getTopSpeedRanking()`**: динамічно створює **`TreeMap<Integer, String> ranking = new TreeMap<>(Collections.reverseOrder());`**, проходить по всіх поточних машинах `vehiclesByPlate.values()`, додає пари `(v.getEffectiveTopSpeed(), v.getLicensePlate() + " (" + v.getModel() + ")")` і повертає готовий відсортований рейтинг для перегонів.
     - **`public int confiscateDestroyedOrWanted()`**:
       - обходить `vehiclesByPlate.entrySet()` за допомогою явного **`Iterator<Map.Entry<K, T>> it = vehiclesByPlate.entrySet().iterator();`**;
       - якщо `v.getDurability() == 0 || v.isWanted()`, безпечно видаляє запис викликом **`it.remove()`** і прибирає ключ (або зменшує лічильник) у відповідному районі `EnumMap`;
       - повертає кількість конфіскованих/списаних авто.
     - **`public double calculateTotalFleetValue()`**: поліморфно підсумовує `v.calculateMarketValue()` по всіх активних авто в `vehiclesByPlate.values()`.
     - **`public Map<K, T> getVehiclesSnapshot()`**: повертає захисну копію `new LinkedHashMap<>(vehiclesByPlate)`.
3. **У `Task5GtaGarageAndHeistHub.main` відтворіть повний сценарій Лос-Сантоса:**
   - Створіть `LosSantosGarage<String, Vehicle> hub = new LosSantosGarage<>();` та припаркуйте 5 авто:
     1. `"LS-001"` — `SportsCar("LS-001", "Pfister Comet SR", 1_145_000.0, 290, 95, false, 15)` $\to$ `VINEWOOD`
     2. `"LS-002"` — `ArmoredVehicle("LS-002", "Karin Kuruma (Armored)", 698_000.0, 235, 100, false, 4)` $\to$ `DOWNTOWN`
     3. `"LS-003"` — `SportsCar("LS-003", "Pegassi Zentorno", 725_000.0, 310, 0, false, 20)` $\to$ `DEL_PERRO` *(міцність `0%` — розбита)*
     4. `"LS-004"` — `ArmoredVehicle("LS-004", "HVY Insurgent Pick-Up", 1_795_000.0, 210, 88, true, 5)` $\to$ `GROVE_STREET` *(розшук LSPD `true`)*
     5. `"LS-005"` — `SportsCar("LS-005", "Grotti Itali GTO", 1_965_000.0, 318, 100, false, 10)` $\to$ `VINEWOOD`
   - Виконайте пошук за номером `"LS-001"` за $O(1)$.
   - Проведіть тюнінг `"LS-001"` у *Los Santos Customs* (`+35` км/год турбо $\to$ швидкість зростає з `305` до `340` км/год, вартість із `$1 167 500` до `$1 220 000`) і викличте **`hub.getTopSpeedRanking()`**, переконавшись, що `"LS-001"` автоматично вийшла на 1-ше місце!
   - Викличте `hub.confiscateDestroyedOrWanted()` — через `Iterator.remove()` мають безпечно видалитися `"LS-003"` та `"LS-004"` (`2` авто).
   - Виведіть фінальний порядок авто у `vehiclesByPlate` (`LinkedHashMap`), облік по районах у `EnumMap`, свіжий рейтинг через `hub.getTopSpeedRanking()` (`TreeMap`) та поліморфну сумарну вартість автопарку (`$4 078 000.00`).

**Очікуваний результат у консолі:**
```text
================ 🏎️ GTA: ЛОС-САНТОС — ГАРАЖ ТА ХАБ ПОГРАБУВАНЬ 🏎️ ================
[1. ПАРКУВАННЯ 5 АВТО У LINKEDHASHMAP ТА ОБЛІК ПО РАЙОНАХ В ENUMMAP]:
  + [VINEWOOD]     LS-001 | SportsCar      | Pfister Comet SR        | 305 км/год | Міцність: 95%  | $1 167 500.00
  + [DOWNTOWN]     LS-002 | ArmoredVehicle | Karin Kuruma (Armored)  | 235 км/год | Міцність: 100% | $878 000.00
  + [DEL_PERRO]    LS-003 | SportsCar      | Pegassi Zentorno        | 330 км/год | Міцність: 0%   | $755 000.00
  + [GROVE_STREET] LS-004 | ArmoredVehicle | HVY Insurgent Pick-Up   | 210 км/год | Міцність: 88%  | $2 020 000.00 [WANTED!]
  + [VINEWOOD]     LS-005 | SportsCar      | Grotti Itali GTO        | 328 км/год | Міцність: 100% | $1 980 000.00

[2. МИТТЄВИЙ ПОШУК ЗА НОМЕРОМ (O(1)) ТА ТЮНІНГ У LOS SANTOS CUSTOMS]:
  🔍 Знайдено за O(1): LS-001 -> Pfister Comet SR (поточна швидкість: 305 км/год)
  🔧 Встановлено турбо-тюнінг (+35 км/год) на LS-001!
     Нова ефективна швидкість: 340 км/год | Нова вартість: $1 220 000.00

  🏁 Динамічний рейтинг швидкості ДО зачистки — getTopSpeedRanking() (TreeMap, reverseOrder):
     #1 | 340 км/год — LS-001 (Pfister Comet SR)
     #2 | 330 км/год — LS-003 (Pegassi Zentorno)
     #3 | 328 км/год — LS-005 (Grotti Itali GTO)
     #4 | 235 км/год — LS-002 (Karin Kuruma (Armored))
     #5 | 210 км/год — LS-004 (HVY Insurgent Pick-Up)

[3. КОНФІСКАЦІЯ РОЗБИТИХ ТА РОЗШУКУВАНИХ АВТО ЧЕРЕЗ ITERATOR.REMOVE()]:
  🚨 [Iterator.remove] Списано розбите авто (міцність 0%): LS-003 (Pegassi Zentorno)
  🚔 [Iterator.remove] Конфісковано авто в розшуку LSPD:   LS-004 (HVY Insurgent Pick-Up)
  Всього видалено: 2 авто | Облік районів в EnumMap оновлено!

[4. ФІНАЛЬНИЙ СТАН АВТОПАРКУ ПІСЛЯ ЗАЧИСТКИ]:
  Порядок паркування в гаражі (LinkedHashMap, 3 авто):
    1. LS-001 | SportsCar      | Pfister Comet SR       | 340 км/год | Вартість: $1 220 000.00
    2. LS-002 | ArmoredVehicle | Karin Kuruma (Armored) | 235 км/год | Вартість: $878 000.00
    3. LS-005 | SportsCar      | Grotti Itali GTO       | 328 км/год | Вартість: $1 980 000.00

  Облік схованок по районах Лос-Сантоса (EnumMap):
    VINEWOOD     -> 2 авто [LS-001, LS-005]
    DOWNTOWN     -> 1 авто [LS-002]
    DEL_PERRO    -> 0 авто []
    GROVE_STREET -> 0 авто []

  Актуальний рейтинг швидкості — getTopSpeedRanking() (TreeMap, O(log n)):
    #1 | 340 км/год — LS-001 (Pfister Comet SR)
    #2 | 328 км/год — LS-005 (Grotti Itali GTO)
    #3 | 235 км/год — LS-002 (Karin Kuruma (Armored))

  💰 Поліморфна загальна вартість готового до пограбування автопарку: $4 078 000.00
===================================================================================
```

---

## ✅ Чек-лист самоперевірки студента перед здачею

Перед тим як виконати `git push`, перевірте кожен пункт:
- [ ] **Термін здачі:** робота закомічена та завантажена у GitHub-репозиторій **до початку наступної пари**.
- [ ] **Компіляція та запуск:** проєкт без помилок проходить **`mvn clean test-compile`**, а метод `main` кожного виконаного завдання завершується коректно.
- [ ] **Пакет та назви класів:** усі файли розміщено у пакеті `semester1.practice14.homework`, а імена головних класів точно відповідають таблиці (`Task1TaskPriorityBoard`, `Task2LeaderboardSortedRegistry`, `Task3GenericCacheEngine`, `Task4OrderAnalyticsOptimizer`, `Task5GtaGarageAndHeistHub`).
- [ ] **Правильний вибір `Map` та правила `null`:** використано саме зазначені реалізації (`EnumMap`, `TreeMap`, `LinkedHashMap`, `HashMap`), а спроби вставки `null`-ключів у `EnumMap` / `TreeMap` обгорнуто у `try-catch`.
- [ ] **Типобезпека `Generics`:** відсутні сирі типи (`Map m = new HashMap()`) та небезпечні конструкції `var m = new HashMap<>()`; у Завданнях 3 і 5 використано власні узагальнені класи (`LruCache<K, V>`, `LosSantosGarage<K, T extends Vehicle>`).
- [ ] **Безпечна ітерація та інкапсуляція:** видалення під час обходу виконується виключно через `Iterator.remove()`, а геттери колекцій повертають захисні копії.
- [ ] **Гігієна репозиторію:** у GitHub не потрапили службові папки `target/`, `../../out` чи `.idea/`.

---

## 📊 Інструкція для викладача: Методика оцінювання

### 1. Зведена таблиця балів та охоплення компетенцій

| Завдання | Клас для перевірки | Макс. бал | Напрям | Які компетенції теми «`Map`, `Generics` та Big-O» перевіряються |
|:---|:---|:---:|:---|:---|
| **Завдання 1** | `Task1TaskPriorityBoard` | **2** | 📋 `EnumMap` + `Iterator` | `EnumMap<Priority, ArrayList<String>>`, порядок `enum`, `getOrDefault`/ініціалізація, заборона `null`-ключів, `Iterator.remove()` |
| **Завдання 2** | `Task2LeaderboardSortedRegistry` | **3** | 🏆 `TreeMap` + `HashMap` | Комбінація $O(1)$ (`HashMap`) та $O(\log n)$ (`TreeMap` з `Collections.reverseOrder()`), оновлення без «привидів», `firstEntry`/`lastEntry`/`subMap`, захисна копія |
| **Завдання 3** | `Task3GenericCacheEngine` | **4** | ⚡ `Generics` + LRU | Узагальнений `LruCache<K, V> extends LinkedHashMap<K, V>` (`accessOrder = true`, `removeEldestEntry`), метрики `hits`/`misses`/`evictions`, поліморфізм `MediaAsset` |
| **Завдання 4** | `Task4OrderAnalyticsOptimizer` | **5** | 🚀 Big-O ($O(n^2) \to O(n)$) | Реалізація й порівняння $O(n^2)$ (`List`) і $O(n)$ (`HashMap<String, Payment>`), підрахунок операцій і часу `System.nanoTime()`, еквівалентність результатів, сума оплат за категоріями у `HashMap<String, Double>` |
| **Завдання 5** | `Task5GtaGarageAndHeistHub` | **5** | 🏎️ **Творче (GTA)** | Узагальнений `LosSantosGarage<K, T extends Vehicle>`, два поля (`LinkedHashMap<K, T>` + `EnumMap`), динамічний звіт `getTopSpeedRanking()` (`TreeMap`), `Iterator.remove()` і поліморфний розрахунок вартості |

---

### 2. Формула підсумкової оцінки та приклади розрахунку

$$\text{Підсумкова оцінка} = \min\left(5,\; \sum \text{Бали за виконані завдання} - \text{Штрафи}\right)$$

- **Приклад А:** Студент виконав **Завдання 4** (`Task4OrderAnalyticsOptimizer`, 5 балів) або творче **Завдання 5** (`Task5GtaGarageAndHeistHub`, 5 балів) без зауважень $\implies \mathbf{5.0\text{ балів}}$.
- **Приклад Б:** Студент виконав **Завдання 1** (2 бали) + **Завдання 2** (3 бали) $= \mathbf{5.0\text{ балів}}$.
- **Приклад В:** Студент виконав **Завдання 2** (3 бали) + **Завдання 3** (4 бали), але забув повернути захисну копію в `getScoresSnapshot()` (штраф $-0.5$) $\implies \min(5, 3 + 4 - 0.5) = \mathbf{5.0\text{ балів}}$ («подушка безпеки» спрацювала!).
- **Приклад Г:** Студент виконав лише **Завдання 3** (4 бали), але передав `accessOrder = false` у `LinkedHashMap` (штраф $-1.5$) $\implies 4 - 1.5 = \mathbf{2.5\text{ бала}}$.

---

### 3. Експрес-алгоритм перевірки GitHub-репозиторію (1–2 хвилини)

1. **Крок 1. Перевірка строків здачі та компіляції:**
   - Відкрийте репозиторій студента на GitHub, переконайтеся, що фінальний коміт зроблено **до початку наступної пари**, пакет має назву `semester1.practice14.homework`, а проєкт компілюється командою `mvn clean test-compile`.
2. **Крок 2. Аудит вибраних реалізацій `Map` та `Generics`:**
   - Перевірте відсутність сирих типів і `var m = new HashMap<>()`.
   - У Завданні 1 перевірте саме `EnumMap`; у Завданні 2 — `TreeMap(Collections.reverseOrder())` і видалення старого ключа при оновленні рахунку; у Завданні 3 — `super(..., true)` (`accessOrder = true`) і `@Override removeEldestEntry`; у Завданні 5 — bounded parameter `<K, T extends Vehicle>`, два поля (`LinkedHashMap` + `EnumMap`) і динамічний метод-звіт `getTopSpeedRanking()`.
3. **Крок 3. Перевірка `Iterator` та Big-O:**
   - Переконайтеся, що видалення під час обходу відбувається через `it.remove()` (без `ConcurrentModificationException`).
   - У Завданні 4 перевірте, що в оптимізованому методі справді немає вкладеного циклу по `payments` (пошук йде виключно через `paymentIndex.get(orderId)` за $O(1)$).
4. **Крок 4. Запуск `main` та звірка контрольних значень:**
   - Запустіть метод `main` і звірте консольний вивід із контрольними тест-кейсами нижче.

---

### 4. Чек-поінти: На що звертати увагу в кожному завданні

#### 🔍 Завдання 1 (`Task1TaskPriorityBoard`):
- [ ] Чи використано саме `EnumMap<Priority, ArrayList<String>>` із передачею `Priority.class` у конструктор.
- [ ] Чи використано `getOrDefault` / безпечну ініціалізацію списків без ризику `NullPointerException`.
- [ ] Чи продемонстровано перехоплення `NullPointerException` при спробі `put(null, ...)`.
- [ ] Чи видаляються виконані задачі (`[DONE]`) виключно через явний `Iterator<String>` (`it.remove()`), видаляючи рівно 4 із 8 задач.

#### 🔍 Завдання 2 (`Task2LeaderboardSortedRegistry`):
- [ ] Чи синхронізовані `HashMap<String, Integer>` та `TreeMap<Integer, String>` (`Collections.reverseOrder()`): при оновленні `"ByteNinja"` (`1820 -> 2220`) старий ключ `1820` має бути видалений із `TreeMap`!
- [ ] Чи правильно передані межі у `subMap(2300, true, 1800, true)` для зворотного порядку (`fromKey > toKey`).
- [ ] Чи повертає `getScoresSnapshot()` справжню захисну копію (зовнішній `put("HACKER", 99999)` не змінює реєстр).
- [ ] Чи перехоплено `NullPointerException` при вставці `null`-ключа в `TreeMap`.

#### 🔍 Завдання 3 (`Task3GenericCacheEngine`):
- [ ] Чи оголошено клас як `LruCache<K, V> extends LinkedHashMap<K, V>` із викликом `super(maxCapacity, 0.75f, true)`.
- [ ] Чи коректно перевизначено `removeEldestEntry(Map.Entry<K, V> eldest)` (`size() > maxCapacity`).
- [ ] Чи переміщує виклик `fetch("VID-01")` елемент у позицію MRU так, що першим витісняється саме `AUD-01`, а не `VID-01`.
- [ ] Чи реалізовано поліморфну ієрархію `MediaAsset` (`VideoClip`, `AudioTrack`) і точний підрахунок `hits`, `misses`, `hitRate`, `evictions` та обсягу кешу (`870.6` МБ).

#### 🔍 Завдання 4 (`Task4OrderAnalyticsOptimizer`):
- [ ] Чи справді реалізовано **два** методи: вкладений цикл по списках ($O(n^2)$) і пошук через індекс `HashMap<String, Payment>` за $O(n)$.
- [ ] Чи збігаються результати обох методів (`9850` matched, `100` unpaid, `50` mismatch).
- [ ] Чи коректно підраховано кількість ітерацій/порівнянь (`49 999 950` проти `19 900`) та реальний час у мс через `System.nanoTime()` у порівняльній таблиці.
- [ ] Чи пораховано фінальну суму підтверджених оплат за категоріями у `HashMap<String, Double>` за сумарний час $O(n)$ (загальна сума `1 727 500.00` грн).

#### 🔍 Завдання 5 (`Task5GtaGarageAndHeistHub`):
- [ ] Чи має контейнер обмежений параметр типу `LosSantosGarage<K, T extends Vehicle>` і **лише дві основні мапи у стані** (`LinkedHashMap<K, T> vehiclesByPlate` та `EnumMap<District, ArrayList<K>>` / `EnumMap<District, Integer>`).
- [ ] Чи реалізовано динамічний метод-звіт `TreeMap<Integer, String> getTopSpeedRanking()` (`Collections.reverseOrder()`), який без ручної синхронізації третього поля коректно показує `LS-001` на #1 (`340` км/год) після тюнінгу і видаляє `LS-003`/`LS-004` після конфіскації.
- [ ] Чи видаляються `LS-003` (`durability == 0`) та `LS-004` (`wanted == true`) через `Iterator<Map.Entry<K, T>>` (`it.remove()`) із оновленням обліку районів у `EnumMap`.
- [ ] Чи поліморфно обчислюється фінальна вартість автопарку (`$4 078 000.00`) і чи збережено порядок паркування у `LinkedHashMap` (`LS-001`, `LS-002`, `LS-005`).

---

### 5. Штрафна шкала (Penalty Guide)

| Порушення | Штраф | Причина застосування |
|:---|:---:|:---|
| **Код не компілюється (`mvn clean test-compile` падає) або не здано до початку наступної пари** | **0 за роботу** | Базова вимога здачі ДЗ |
| **Замість вказаної реалізації `Map` використано звичайний `HashMap` (наприклад, замість `EnumMap` чи `TreeMap`)** | **-1.5** | Невиконання ключової мети вибору спеціалізованої `Map` |
| **У `LruCache` не ввімкнено `accessOrder = true` (виходить FIFO замість LRU)** | **-1.5** | Помилкова реалізація алгоритму LRU |
| **Пряме видалення з колекції/мапи всередині `for-each` (або відсутній `Iterator.remove()`)** | **-1.5** | Порушення вимоги безпечної ітерації (ризик `ConcurrentModificationException`) |
| **У Завданні 2 при оновленні рахунку не видалено старий ключ із `TreeMap` (або у Завданні 5 не оновлено `EnumMap` після видалення авто)** | **-1.0** | Порушення цілісності даних між структурами («записи-привиди») |
| **У Завданні 4 «оптимізований» метод все одно містить лінійний пошук $O(n)$ усередині циклу** | **-2.0** | Відсутня реальна оптимізація Big-O з $O(n^2)$ до $O(n)$ |
| **Сирі типи (`Map m = new HashMap()`), `var m = new HashMap<>()` або відсутнє захисне копіювання** | **-0.5 – -1.0** | Порушення типобезпеки `Generics` та інкапсуляції |
| **Залито службові папки `target/`, `../../out`, `.idea/` у GitHub** | **-0.5** | Порушення гігієни Git-репозиторію |

---

### 6. Контрольні тестові випадки (Test Cases) для швидкої перевірки

1. **Завдання 1 (`Task1TaskPriorityBoard`):**
   - Початкова кількість задач: **8** (по **2** у кожному рівні `LOW`, `MEDIUM`, `HIGH`, `CRITICAL`).
   - Порядок виведення ключів суворо відповідає оголошенню `enum`: `LOW -> MEDIUM -> HIGH -> CRITICAL`.
   - Спроба `board.put(null, ...)` гарантовано кидає `NullPointerException` (перехоплюється в `try-catch`).
   - `removeCompletedTasks(board)` через `Iterator.remove()` видаляє рівно **4** задачі з `[DONE]`, залишається **4** активні задачі (по **1** на кожен пріоритет).
2. **Завдання 2 (`Task2LeaderboardSortedRegistry`):**
   - Початково додано **6** гравців; після оновлення `"ByteNinja"` (`1820 -> 2220`) у `TreeMap` має залишитися рівно **6** записів (старий ключ `1820` відсутній!).
   - `getScore("NovaStar") == 2100`, `getScore("GhostPlayer") == -1`.
   - `firstEntry()` = `2480=PixelQueen`, `lastEntry()` = `1290=ShadowFox`.
   - `subMap(2300, true, 1800, true)` повертає рівно **3** записи: `{2220=ByteNinja, 2100=NovaStar, 1960=IronByte}`.
   - Спроба `treeMap.put(null, ...)` кидає `NullPointerException`.
   - Після `getScoresSnapshot().put("HACKER", 99999)` оригінальний реєстр повертає `getScore("HACKER") == -1` і `size == 6`.
3. **Завдання 3 (`Task3GenericCacheEngine`):**
   - При `maxCapacity = 3` після вставки `VID-01`, `AUD-01`, `VID-02` та виклику `fetch("VID-01")` порядок ключів стає `[AUD-01, VID-02, VID-01]`.
   - `fetch("UNKNOWN")` повертає `null` (`misses == 1`).
   - Вставка `AUD-02` витісняє саме **`AUD-01`** (`evictions == 1`), порядок стає `[VID-02, VID-01, AUD-02]`.
   - Після `fetch("VID-02")` і вставки `VID-03` витісняється саме **`VID-01`** (`evictions == 2`), фінальний порядок: `[AUD-02, VID-02, VID-03]`.
   - Фінальна сума розмірів активного кешу: `45.6 + 315.0 + 510.0 = 870.6 МБ`.
   - Фінальні метрики: `Hits = 2`, `Misses = 1`, `Hit Rate = 66.67%`, `Evictions = 2`.
4. **Завдання 4 (`Task4OrderAnalyticsOptimizer`):**
   - Вхідні дані: `10 000` замовлень і `9 900` оплат (розвернутих через `Collections.reverse`).
   - Результати обох методів (`reconcileNaiveO2` та `reconcileFastON`) абсолютно ідентичні: `matched = 9 850`, `unpaid = 100`, `mismatch = 50`.
   - Кількість операцій: наївний метод — рівно **`49 999 950`** порівнянь ($\frac{9900 \times 9901}{2} + 100 \times 9900$); оптимізований метод — рівно **19 900** операцій (`9 900 put + 10 000 get`), зменшення у **2512.56 раза**.
   - Підсумок підтверджених оплат за категоріями у `HashMap<String, Double>` (загальна складність $O(n)$, порядок виведення категорій може бути довільним):
     - `Books`: `240 000.00` грн (`2 400` замовлень);
     - `Electronics`: `375 000.00` грн (`2 500` замовлень);
     - `Gaming`: `500 000.00` грн (`2 500` замовлень);
     - `Home`: `612 500.00` грн (`2 450` замовлень);
     - Загальна підтверджена виручка: **`1 727 500.00` грн**.
5. **Завдання 5 (`Task5GtaGarageAndHeistHub`):**
   - Паркування 5 авто у `LosSantosGarage<String, Vehicle>` (два поля: `LinkedHashMap<K, T> vehiclesByPlate` та `EnumMap` по районах):
     - `LS-001` (`305` км/год, `$1 167 500`), `LS-002` (`235` км/год, `$878 000`), `LS-003` (`330` км/год, `durability=0`), `LS-004` (`210` км/год, `wanted=true`), `LS-005` (`328` км/год, `$1 980 000`).
   - Після тюнінгу `LS-001` (`+35` км/год): ефективна швидкість стає **`340` км/год**, вартість — **`$1 220 000.00`**; динамічний виклик `getTopSpeedRanking()` повертає `TreeMap` із `LS-001` на **1-му місці** (`340`, `330`, `328`, `235`, `210`).
   - `confiscateDestroyedOrWanted()` через `Iterator.remove()` видаляє рівно **2** авто (`LS-003` і `LS-004`), залишає **3** авто у `vehiclesByPlate` (`LinkedHashMap`) у порядку паркування: `[LS-001, LS-002, LS-005]`.
   - Стан `EnumMap` після зачистки: `VINEWOOD -> 2` (`[LS-001, LS-005]`), `DOWNTOWN -> 1` (`[LS-002]`), `DEL_PERRO -> 0` (`[]`), `GROVE_STREET -> 0` (`[]`).
   - Повторний виклик `getTopSpeedRanking()` після зачистки повертає рівно **3** записи: `340 -> LS-001`, `328 -> LS-005`, `235 -> LS-002`.
   - Поліморфна загальна вартість автопарку: `1 220 000 + 878 000 + 1 980 000 = $4 078 000.00`.

---

### 7. Шаблони швидкого зворотного зв'язку (Feedback Snippets)

- 🌟 **Відмінно (5/5):** *«Чудова робота! Ви впевнено обираєте спеціалізовані реалізації `Map` (`LinkedHashMap`, `TreeMap`, `EnumMap`, `HashMap`), грамотно поєднуєте їх із `Generics` та ООП, безпечно модифікуєте колекції через `Iterator.remove()` і наочно демонструєте переваги оптимізації Big-O ($O(n^2) \to O(n)$). Збірка проходить без помилок, роботу здано вчасно. Оцінка: 5/5!»*
- 👍 **Добре (з незначними зауваженнями):** *«Завдання виконано якісно, основні механізми `Map` та `Generics` працюють коректно. Зверніть увагу на синхронність оновлення допоміжних індексів (`TreeMap` / `EnumMap`) при зміні або видаленні записів, а також завжди повертайте захисні копії у геттерах інкапсульованих мап.»*
- ⚠️ **Потребує доопрацювання:** *«У роботі виявлено суттєві недоліки: не увімкнено `accessOrder = true` у `LruCache`, або залишено вкладений пошук $O(n^2)$ у методі оптимізації, або видалення виконується напряму в `for-each` замість `Iterator.remove()`. Будь ласка, виправте ці пункти, перевірте `mvn clean test-compile` і оновіть коміт у GitHub.»*
