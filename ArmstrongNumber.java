# Java Programming — Full Lab Revision
### Aditya University — B.Tech AI & ML | Course Code: 2411T006

> All 5 units. Every concept + code. One file for lab exam prep.

---

## Index

| Unit | Topic | Files |
|------|-------|-------|
| [Unit 1](#unit-1--introduction-to-java) | Control Statements, Arrays | [unit1/](./unit1/) |
| [Unit 2](#unit-2--concepts-of-class) | Class, Object, Constructor, Overloading, Strings | [unit2/](./unit2/) |
| [Unit 3](#unit-3--inheritance--interfaces) | Inheritance, Abstract, Interface | [unit3/](./unit3/) |
| [Unit 4](#unit-4--packages--collections--file-io) | Packages, Collections, File I/O | [unit4/](./unit4/) |
| [Unit 5](#unit-5--exception-handling--multithreading--jdbc) | Exceptions, Threads, JDBC | [unit5/](./unit5/) |
| [How to Run](#how-to-run) | Compile and run commands | — |
| [JDBC Setup](#jdbc-setup) | MySQL + connector setup | — |

---

## How to Run

```bash
# Compile
javac FileName.java

# Run
java FileName

# JDBC only — needs connector JAR on classpath
javac -cp .;mysql-connector-j-8.x.xx.jar JdbcCrud.java
java  -cp .;mysql-connector-j-8.x.xx.jar JdbcCrud
```

---

## Unit 1 — Introduction to Java

**Files:** [unit1/](./unit1/)

### Java Basics

**JVM Architecture:**
- **JDK** = Java Development Kit (write + compile)
- **JRE** = Java Runtime Environment (run)
- **JVM** = Java Virtual Machine (executes bytecode — makes Java platform independent)

**Flow:** `.java` source → `javac` compiler → `.class` bytecode → JVM executes

**Java features:** Object-oriented, Platform independent, Strongly typed, Automatic garbage collection, Multithreaded

---

### Data Types and Operators

```java
// Primitive types
int    a  = 10;
double b  = 3.14;
char   c  = 'A';
boolean d = true;
long   e  = 100000L;
float  f  = 2.5f;

// Type conversion
int    x = 10;
double y = x;        // implicit (widening) — safe, no data loss
int    z = (int) y;  // explicit cast (narrowing) — may lose data

// Operators
// Arithmetic: + - * / %
// Relational: == != > < >= <=
// Logical:    && || !
// Bitwise:    & | ^ ~ << >>
// Ternary:    condition ? value_if_true : value_if_false
int max = (a > 5) ? a : 5;
```

---

### Control Statements

```java
// if-else
if (x > 0)      System.out.println("Positive");
else if (x < 0) System.out.println("Negative");
else            System.out.println("Zero");

// switch
switch (day) {
    case 1: System.out.println("Monday");  break;
    case 2: System.out.println("Tuesday"); break;
    default: System.out.println("Other");
}

// for
for (int i = 0; i < 5; i++) System.out.print(i + " ");

// while
int i = 0;
while (i < 5) { System.out.print(i + " "); i++; }

// do-while — runs at least once
do { System.out.print(i + " "); i++; } while (i < 5);

// break — exits loop
// continue — skips current iteration
```

---

### Practice 1 — Control Statements

**a. Prime Numbers — [PrimeNumbers.java](./unit1/PrimeNumbers.java)**
```java
for (int i = 2; i <= 100; i++) {
    boolean isPrime = true;
    for (int j = 2; j <= Math.sqrt(i); j++) {
        if (i % j == 0) { isPrime = false; break; }
    }
    if (isPrime) System.out.print(i + " ");
}
```
> Check divisibility up to √i only — if no divisor found, it's prime.

**b. Fibonacci Even Sum — [FibonacciEvenSum.java](./unit1/FibonacciEvenSum.java)**
```java
int a = 0, b = 1, sum = 0;
while (a <= n) {
    if (a % 2 == 0) sum += a;
    int temp = a + b; a = b; b = temp;
}
```

**c. Armstrong Number — [ArmstrongNumber.java](./unit1/ArmstrongNumber.java)**
```java
// 153 = 1^3 + 5^3 + 3^3 = 153  ← Armstrong
int digits = String.valueOf(num).length();
int sum = 0;
while (num > 0) {
    int digit = num % 10;
    sum += (int) Math.pow(digit, digits);
    num /= 10;
}
if (sum == original) // Armstrong
```

---

### Practice 2 — Arrays

**Arrays — fixed size, same type, index starts at 0**

```java
int[] arr = {5, 3, 1, 4, 2};
arr.length          // 5
arr[0]              // 5 — first element
arr[arr.length - 1] // 2 — last element

// Enhanced for loop
for (int x : arr) System.out.print(x + " ");

// 2D array
int[][] matrix = {{1,2},{3,4}};
matrix[0][1]   // 2
```

**a. Sort — [SortArray.java](./unit1/SortArray.java)**
```java
// Bubble sort — compare adjacent, swap if wrong order
for (int i = 0; i < n - 1; i++)
    for (int j = 0; j < n - i - 1; j++)
        if (arr[j] > arr[j+1]) { /* swap */ }

// Or just use: Arrays.sort(arr);
```

**b. Max/Min — [MaxMinArray.java](./unit1/MaxMinArray.java)**
```java
int max = arr[0], min = arr[0];
for (int i = 1; i < arr.length; i++) {
    if (arr[i] > max) max = arr[i];
    if (arr[i] < min) min = arr[i];
}
```

**c. Remove Duplicates — [RemoveDuplicates.java](./unit1/RemoveDuplicates.java)**
```java
// LinkedHashSet removes duplicates and keeps insertion order
LinkedHashSet<Integer> set = new LinkedHashSet<>();
for (int x : arr) set.add(x);
```

---

## Unit 2 — Concepts of Class

**Files:** [unit2/](./unit2/)

### Class and Object

```java
class Student {
    // fields (instance variables)
    String name;
    int age;

    // constructor — called when object is created, same name as class, no return type
    Student(String name, int age) {
        this.name = name;   // 'this' refers to current object
        this.age  = age;
    }

    // method
    void display() {
        System.out.println(name + " " + age);
    }
}

// Create object
Student s = new Student("Alice", 22);
s.display();
```

**Keywords:**
- `this` — refers to current object's fields/methods
- `static` — belongs to class, not object. Called as `ClassName.method()`
- `final` — variable = constant, method = can't override, class = can't extend

---

### Constructor Overloading — [ConstructorOverloading.java](./unit2/ConstructorOverloading.java)

Multiple constructors with different parameter lists. Java picks the right one based on arguments passed.

```java
Person(String name) { ... }                    // 1 param
Person(String name, int age) { ... }           // 2 params
Person(String name, int age, String city) { .. }// 3 params

Person p1 = new Person("Alice");
Person p2 = new Person("Bob", 25);
Person p3 = new Person("Charlie", 23, "Chennai");
```

---

### Method Overloading — [MethodOverloading.java](./unit2/MethodOverloading.java)

Same method name, different parameter types or count. Resolved at **compile time**.

```java
int    add(int a, int b)       { return a + b; }
int    add(int a, int b, int c){ return a + b + c; }
double add(double a, double b) { return a + b; }
String add(String a, String b) { return a + b; }
```

> **Overloading** = same name, different params (compile time)
> **Overriding** = subclass redefines parent method (runtime)

---

### String Class — [StringPrograms.java](./unit2/StringPrograms.java)

```java
String s = "Hello World";

s.length()              // 11
s.charAt(0)             // 'H'
s.toUpperCase()         // "HELLO WORLD"
s.toLowerCase()         // "hello world"
s.contains("World")     // true
s.replace("World","Java")// "Hello Java"
s.substring(6)          // "World"
s.substring(0, 5)       // "Hello"
s.trim()                // removes leading/trailing spaces
s.split(" ")            // ["Hello", "World"]
s.indexOf("o")          // 4
s.equals("Hello World") // true (content compare)
s == "Hello World"      // DON'T use == for strings, use .equals()

// StringBuilder — mutable string (use when modifying frequently)
StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");
sb.insert(5, ",");
sb.reverse();
String result = sb.toString();
```

**String Practice:**
```java
// Pangram — contains all 26 letters
boolean[] seen = new boolean[26];
for (char c : s.toLowerCase().toCharArray())
    if (c >= 'a' && c <= 'z') seen[c - 'a'] = true;

// Anagram — same chars, different order
// Sort both strings and compare
char[] a = s1.toCharArray(); Arrays.sort(a);
char[] b = s2.toCharArray(); Arrays.sort(b);
Arrays.equals(a, b);  // true = anagram
```

---

## Unit 3 — Inheritance & Interfaces

**Files:** [unit3/](./unit3/)

### Inheritance

Inheritance = child class acquires properties and methods of parent class.
Use `extends` keyword. Promotes code reuse.

```java
class Animal {
    void eat() { System.out.println("Animal eats"); }
}

class Dog extends Animal {
    void bark() { System.out.println("Dog barks"); }
}

Dog d = new Dog();
d.eat();   // inherited from Animal
d.bark();  // own method
```

**Types:**
- **Single** — one parent, one child
- **Multilevel** — A → B → C (chain)
- **Multiple** — not allowed with classes in Java, use **interfaces**
- **Hierarchical** — one parent, multiple children

**`super` keyword:**
```java
class Dog extends Animal {
    Dog() {
        super();          // calls Animal's constructor
    }
    void display() {
        super.eat();      // calls Animal's eat()
    }
}
```

---

### Multilevel Inheritance — [MultilevelInheritance.java](./unit3/MultilevelInheritance.java)

```java
class Animal  { void eat()  { ... } }          // Level 1
class Dog extends Animal { void bark() { ... } } // Level 2
class Puppy extends Dog  { void weep() { ... } } // Level 3

Puppy p = new Puppy();
p.eat();   // from Animal (level 1)
p.bark();  // from Dog    (level 2)
p.weep();  // own         (level 3)
```

---

### Method Overriding + Dynamic Method Dispatch

Subclass provides its own implementation of a parent method. Resolved at **runtime**.

```java
class Animal {
    void sound() { System.out.println("Animal sound"); }
}
class Dog extends Animal {
    @Override
    void sound() { System.out.println("Dog barks"); }  // overrides
}

Animal a = new Dog();   // parent reference, child object
a.sound();              // prints "Dog barks" — runtime decision
// This is Dynamic Method Dispatch (runtime polymorphism)
```

---

### Abstract Class — [ShapeArea.java](./unit3/ShapeArea.java)

Abstract class cannot be instantiated. Used as a blueprint.
Abstract method has no body — subclass MUST implement it.

```java
abstract class Shape {
    abstract double area();   // no body — must override

    void display() {          // concrete method — can use directly
        System.out.println("Area: " + area());
    }
}

class Circle extends Shape {
    double r;
    Circle(double r) { this.r = r; }
    double area() { return Math.PI * r * r; }   // must implement
}

// Shape s = new Shape();  // ERROR — can't instantiate abstract class
Shape s = new Circle(5);   // OK — reference of abstract type
s.display();
```

---

### Interface — [MultipleInheritance.java](./unit3/MultipleInheritance.java)

Interface = 100% abstract. All methods are public abstract by default.
Used to achieve **multiple inheritance** in Java.

```java
interface Flyable  { void fly(); }
interface Swimmable { void swim(); }

class Duck implements Flyable, Swimmable {
    public void fly()  { System.out.println("Duck flies"); }
    public void swim() { System.out.println("Duck swims"); }
}
```

> **Abstract class vs Interface:**
> Abstract class = partial implementation, single inheritance.
> Interface = no implementation (unless default), multiple inheritance.

---

## Unit 4 — Packages, Collections & File I/O

**Files:** [unit4/](./unit4/)

### Packages

Package = folder/namespace to organize classes. Avoids name conflicts.

```java
// Declare package at top of file
package mypackage;

public class MyClass { ... }

// Import in another file
import mypackage.MyClass;
```

**Access Specifiers:**

| Modifier | Same class | Same package | Subclass | Everywhere |
|----------|-----------|--------------|----------|------------|
| `private`   | ✓ | ✗ | ✗ | ✗ |
| (default)   | ✓ | ✓ | ✗ | ✗ |
| `protected` | ✓ | ✓ | ✓ | ✗ |
| `public`    | ✓ | ✓ | ✓ | ✓ |

---

### File I/O — [FileEvenOdd.java](./unit4/FileEvenOdd.java)

```java
import java.io.*;

// Write to file
BufferedWriter bw = new BufferedWriter(new FileWriter("file.txt"));
bw.write("Hello\n");
bw.close();

// Read from file
BufferedReader br = new BufferedReader(new FileReader("file.txt"));
String line;
while ((line = br.readLine()) != null)
    System.out.println(line);
br.close();

// FileInputStream / FileOutputStream — for binary/byte data
// FileReader / FileWriter — for character/text data
// BufferedReader / BufferedWriter — wraps above, adds buffering (faster)
```

---

### Collections Framework — [CollectionsDemo.java](./unit4/CollectionsDemo.java)

**Hierarchy:** `Collection` → `List`, `Set`, `Queue` | `Map` (separate)

```java
// ArrayList — ordered, duplicates allowed, dynamic array
ArrayList<String> list = new ArrayList<>();
list.add("A"); list.add("B"); list.add("A");  // duplicates ok
list.get(0);       // "A"
list.remove("B");
list.size();

// LinkedList — doubly linked, fast insert/delete at ends
LinkedList<Integer> ll = new LinkedList<>();
ll.addFirst(1); ll.addLast(5);

// HashMap — key-value, unordered, one null key allowed
HashMap<String, Integer> map = new HashMap<>();
map.put("Alice", 85);
map.get("Alice");      // 85
map.containsKey("Bob");
for (Map.Entry<String,Integer> e : map.entrySet())
    System.out.println(e.getKey() + " = " + e.getValue());

// TreeMap — key-value, sorted by key
TreeMap<String, Integer> tmap = new TreeMap<>(map);

// HashSet — no duplicates, unordered
HashSet<Integer> hset = new HashSet<>();
hset.add(1); hset.add(1);  // second add ignored

// TreeSet — no duplicates, sorted
TreeSet<Integer> tset = new TreeSet<>();

// Iterator — traverse any Collection
Iterator<String> it = list.iterator();
while (it.hasNext()) System.out.println(it.next());

// Comparator — custom sort logic
list.sort(Comparator.comparingInt(String::length));  // sort by length
```

> **Comparable** = class defines its own natural order (`compareTo` inside class)
> **Comparator** = external comparison logic passed to sort method

---

## Unit 5 — Exception Handling, Multithreading & JDBC

**Files:** [unit5/](./unit5/)

### Exception Handling — [ExceptionHandling.java](./unit5/ExceptionHandling.java)

Exception = runtime error that disrupts normal flow.

```java
try {
    // risky code
    int result = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("Error: " + e.getMessage());
} catch (Exception e) {
    System.out.println("General error");   // catch-all — put last
} finally {
    // always runs — use for cleanup (close file, DB connection etc.)
    System.out.println("finally block");
}
```

**Keywords:**
- `try` — wraps risky code
- `catch` — handles specific exception
- `finally` — always runs, even if exception not thrown
- `throw` — manually throw an exception: `throw new ArithmeticException("msg")`
- `throws` — declares method may throw: `void method() throws IOException`

**Checked vs Unchecked:**
- **Checked** — must handle at compile time (IOException, SQLException)
- **Unchecked** — runtime exceptions, don't have to handle (NullPointerException, ArrayIndexOutOfBoundsException)

**User-defined Exception:**
```java
class AgeException extends Exception {
    AgeException(String msg) { super(msg); }
}

void validate(int age) throws AgeException {
    if (age < 18) throw new AgeException("Too young: " + age);
}

try {
    validate(15);
} catch (AgeException e) {
    System.out.println(e.getMessage());
}
```

**Common built-in exceptions:**

| Exception | Cause |
|-----------|-------|
| `ArithmeticException` | Division by zero |
| `NullPointerException` | Using null reference |
| `ArrayIndexOutOfBoundsException` | Invalid array index |
| `NumberFormatException` | `Integer.parseInt("abc")` |
| `ClassCastException` | Invalid type cast |
| `StackOverflowError` | Infinite recursion |

---

### Multithreading — [Multithreading.java](./unit5/Multithreading.java)

Thread = lightweight subprocess. Multithreading = multiple threads running concurrently.

**Thread Lifecycle:** New → Runnable → Running → Blocked/Waiting → Terminated

**Method 1 — Extend Thread:**
```java
class MyThread extends Thread {
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println("Hello");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            // sleep(ms) pauses thread — must handle InterruptedException
        }
    }
}
MyThread t = new MyThread();
t.start();   // starts thread — calls run() in new thread
// t.run()  — DON'T call run() directly — runs in current thread, not new one
```

**Method 2 — Implement Runnable (preferred):**
```java
class MyRunnable implements Runnable {
    public void run() { System.out.println("Running"); }
}
Thread t = new Thread(new MyRunnable());
t.start();
```

**Thread methods:**
```java
t.start()           // start thread
t.join()            // wait for thread to finish before continuing
t.sleep(ms)         // pause thread for ms milliseconds (static)
t.setPriority(n)    // 1 (MIN) to 10 (MAX), default 5
t.isAlive()         // true if thread still running
```

**Synchronization — Producer-Consumer:**
```java
// synchronized method — only one thread enters at a time
synchronized void produce(int val) throws InterruptedException {
    while (available) wait();    // release lock and wait
    item = val;
    available = true;
    notify();                    // wake up waiting thread
}
```

> `wait()` — releases lock and waits for `notify()`
> `notify()` — wakes up one waiting thread
> `synchronized` — ensures only one thread accesses block at a time

---

### JDBC — [JdbcCrud.java](./unit5/JdbcCrud.java)

JDBC = Java Database Connectivity. API to connect Java with databases.

**JDBC Architecture:** Java App → JDBC API → Driver Manager → JDBC Driver → Database

**Types of Drivers:**
1. Type 1 — JDBC-ODBC bridge (deprecated)
2. Type 2 — Native API driver
3. Type 3 — Network Protocol driver
4. Type 4 — Thin driver (pure Java, most used — e.g. MySQL Connector/J)

**JDBC Steps:**
```java
// 1. Load driver (auto in JDBC 4.0+)
// Class.forName("com.mysql.cj.jdbc.Driver");

// 2. Get connection
Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/studentdb", "root", "password"
);

// 3. Create statement
Statement st = con.createStatement();

// 4. Execute query
st.execute("CREATE TABLE ...");                      // DDL
st.executeUpdate("INSERT INTO ...");                 // DML — returns rows affected
ResultSet rs = st.executeQuery("SELECT * FROM ...");// DQL — returns rows

// 5. Process ResultSet
while (rs.next()) {
    rs.getInt("id");
    rs.getString("name");
    rs.getDouble("score");
}

// 6. Close
con.close();
```

**PreparedStatement — safer, prevents SQL injection:**
```java
PreparedStatement ps = con.prepareStatement(
    "INSERT INTO students(name, score) VALUES(?, ?)"
);
ps.setString(1, "Alice");
ps.setInt(2, 85);
ps.executeUpdate();
```

**Full CRUD:**
```java
// CREATE
st.execute("INSERT INTO students(name,score) VALUES('Alice',85)");

// READ
ResultSet rs = st.executeQuery("SELECT * FROM students");
while (rs.next()) System.out.println(rs.getString("name"));

// UPDATE
st.execute("UPDATE students SET score=95 WHERE name='Alice'");

// DELETE
st.execute("DELETE FROM students WHERE name='Bob'");
```

---

## JDBC Setup

**Step 1 — Install MySQL**
```
https://dev.mysql.com/downloads/installer/
Install MySQL Community Server + Workbench
```

**Step 2 — Create database**
```sql
-- In MySQL shell or Workbench:
CREATE DATABASE studentdb;
USE studentdb;
```

**Step 3 — Download MySQL Connector/J**
```
https://dev.mysql.com/downloads/connector/j/
Download ZIP → extract → find mysql-connector-j-8.x.xx.jar
```

**Step 4 — Compile and run**
```bash
# Windows
javac -cp .;mysql-connector-j-8.x.xx.jar JdbcCrud.java
java  -cp .;mysql-connector-j-8.x.xx.jar JdbcCrud

# Linux/Mac
javac -cp .:mysql-connector-j-8.x.xx.jar JdbcCrud.java
java  -cp .:mysql-connector-j-8.x.xx.jar JdbcCrud
```

**Step 5 — Update password in JdbcCrud.java**
```java
static final String PASS = "yourpassword";  // change to your MySQL root password
```

---

## Quick Reference — Key Concepts

| Concept | One-liner |
|---------|-----------|
| JVM | Executes bytecode — makes Java platform independent |
| `this` | Refers to current object's instance variables |
| `static` | Belongs to class, not object — shared across all instances |
| `final` | Variable = constant, method = no override, class = no extend |
| `super` | Refers to parent class constructor or method |
| Constructor | Same name as class, no return type, called on `new` |
| Overloading | Same name, different params — compile time |
| Overriding | Subclass redefines parent method — runtime |
| Abstract class | Can't instantiate, has abstract methods subclass must implement |
| Interface | All abstract, enables multiple inheritance |
| Dynamic Dispatch | Parent ref, child object — runtime decides which method to call |
| Checked exception | Must handle at compile time (IOException) |
| Unchecked exception | Runtime exceptions (NullPointerException) |
| `finally` | Always runs — use for cleanup |
| `synchronized` | Only one thread enters at a time |
| `wait()` | Releases lock and waits for notify |
| `notify()` | Wakes one waiting thread |
| `Thread.sleep(ms)` | Pauses thread for ms milliseconds |
| `t.start()` | Starts thread in new execution path |
| `t.join()` | Waits for thread to finish |
| JDBC Type 4 | Pure Java thin driver — used for MySQL |
| `PreparedStatement` | Safer than Statement — prevents SQL injection |
| `ResultSet` | Holds rows returned by SELECT query |
| ArrayList | Ordered, duplicates allowed, dynamic array |
| HashMap | Key-value pairs, unordered |
| TreeMap | Key-value pairs, sorted by key |
| HashSet | No duplicates, unordered |
| TreeSet | No duplicates, sorted |
| Iterator | Traverse any Collection |
| Comparable | Class defines its own natural sort order |
| Comparator | External sort logic passed to sort method |

---

*Aditya University — B.Tech AI & ML — Java Programming (2411T006)*