# ⚡ LAMBDAFORGE
### Where Functional Thinking Meets Java Reflection

<div align="center">

![Typing SVG](https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=700&size=24&duration=2500&pause=700&color=9B7CFF&center=true&vCenter=true&width=800&lines=Think+Functionally.+Code+Elegantly.;One+Interface.+Multiple+Lambda+Expressions.;Explore+the+Power+of+Java+Reflection.;Welcome+to+LAMBDAFORGE.)

<br/>

![Java](https://img.shields.io/badge/JAVA-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Lambda](https://img.shields.io/badge/LAMBDA-8B5CF6?style=for-the-badge&logo=java&logoColor=white)
![Reflection](https://img.shields.io/badge/REFLECTION-06B6D4?style=for-the-badge&logo=java&logoColor=white)
![Status](https://img.shields.io/badge/STATUS-LEARNING-22C55E?style=for-the-badge)

**A Java exploration of functional interfaces, lambda expressions, string processing, and object reflection.**

</div>

---

## ◈ THE CONCEPT

What happens when traditional Java programming meets functional programming?

**LAMBDAFORGE** explores that connection through four independent programs. From performing arithmetic with lambda expressions to inspecting an object's internal structure using reflection, every program demonstrates a different Java concept.

> "Less boilerplate. More logic. Deeper understanding."

---

## ⚙️ PROJECT MODULES

<table>
<tr>
<td width="50%" valign="top">

### 01 — CALCULATOR ENGINE

**Functional Interface + Lambda**

- Addition
- Subtraction
- Multiplication
- Division
- Division-by-zero protection

```java
Calculator addition = (a, b) -> a + b;
```

</td>
<td width="50%" valign="top">

### 02 — STRING TRANSFORMER

**Lambda-based Case Conversion**

- Original string
- Uppercase conversion
- Lowercase conversion

```java
input -> input.toUpperCase();
```

</td>
</tr>
<tr>
<td width="50%" valign="top">

### 03 — DUPLICATE ELIMINATOR

**Lambda + Function Interface**

- Character traversal
- Duplicate detection
- Original character order preserved

```java
Function<String, String> unique = input -> {
    // Remove repeated characters
    return result.toString();
};
```

</td>
<td width="50%" valign="top">

### 04 — REFLECTION INSPECTOR

**Java Reflection API**

- Employee class inspection
- Field identification
- Constructor retrieval
- Method identification
- Object information

```java
Class<?> type = employee.getClass();
```

</td>
</tr>
</table>

---

## 🧩 SYSTEM ARCHITECTURE — CLASS DIAGRAM

The relationship between the functional interfaces, lambda implementations, and Employee reflection module.

```mermaid
classDiagram
    direction TB

    class Calculator {
        <<functional interface>>
        +calculate(double a, double b) double
    }

    class CalculatorLambda {
        +main(String[] args) void
    }

    class StringProcessor {
        <<functional interface>>
        +process(String input) String
    }

    class StringCaseConversion {
        +main(String[] args) void
    }

    class Function {
        <<Java Functional Interface>>
        +apply(String input) String
    }

    class RemoveDuplicateCharacters {
        +main(String[] args) void
    }

    class Employee {
        -int employeeId
        -String employeeName
        -double salary
        +Employee()
        +Employee(int id, String name, double salary)
        +displayDetails() void
        +calculateAnnualSalary() double
        +updateSalary(double salary) void
    }

    class EmployeeReflection {
        +main(String[] args) void
    }

    Calculator <|.. CalculatorLambda : lambda implementation
    StringProcessor <|.. StringCaseConversion : lambda implementation
    Function <.. RemoveDuplicateCharacters : lambda implementation
    EmployeeReflection --> Employee : inspects
```

---

## ∑ ARITHMETIC FLOW DIAGRAM

How does the calculator process two numbers using a functional interface?

```mermaid
flowchart TD
    A([START]) --> B[/Enter Two Numbers/]
    B --> C[Create Calculator Functional Interface]
    C --> D[Define Lambda Expressions]
    D --> E{Select Operation}
    E -->|Addition| F[Result = A + B]
    E -->|Subtraction| G[Result = A - B]
    E -->|Multiplication| H[Result = A * B]
    E -->|Division| I{Is B Zero?}
    I -->|Yes| J[Display Division Error]
    I -->|No| K[Result = A / B]
    F --> L[/Display Result/]
    G --> L
    H --> L
    K --> L
    J --> M([END])
    L --> M
```

### Lambda execution example

| Operation | Input | Output |
|---|---|---:|
| Addition | 20 + 5 | 25 |
| Subtraction | 20 - 5 | 15 |
| Multiplication | 20 × 5 | 100 |
| Division | 20 ÷ 5 | 4 |

---

## 🔄 STRING PROCESSING FLOW

```mermaid
flowchart TD
    A([START]) --> B[/Read Input String/]
    B --> C[Pass String to Lambda]
    C --> D{Choose Transformation}
    D -->|Uppercase| E[Convert to Uppercase]
    D -->|Lowercase| F[Convert to Lowercase]
    E --> G[Display Transformed String]
    F --> G
    G --> H([END])
```

### Duplicate removal flow

```mermaid
flowchart TD
    A([START]) --> B[/Input String/]
    B --> C[Create LinkedHashSet]
    C --> D[Read Each Character]
    D --> E{Character Already Present?}
    E -->|No| F[Add Character]
    E -->|Yes| G[Skip Character]
    F --> H{More Characters?}
    G --> H
    H -->|Yes| D
    H -->|No| I[Build Result String]
    I --> J[/Display Unique Characters/]
    J --> K([END])
```

**Why LinkedHashSet?**

It removes duplicates while maintaining the insertion order of characters.

Example:

```text
INPUT  : programming
OUTPUT : progamin
```

---

## 🔍 REFLECTION — OBJECT INSPECTION

Reflection allows Java programs to inspect class information at runtime.

Our Employee class contains:

| Component | Details |
|---|---|
| Class | Employee |
| Fields | employeeId, employeeName, salary |
| Constructors | Default and parameterized |
| Methods | displayDetails(), calculateAnnualSalary(), updateSalary() |

### Reflection execution flow

```mermaid
flowchart TD
    A([START]) --> B[Create Employee Object]
    B --> C[Call getClass]
    C --> D[Retrieve Class Information]
    D --> E[Get Declared Fields]
    E --> F[Get Declared Constructors]
    F --> G[Get Declared Methods]
    G --> H[Print Object Class Details]
    H --> I([END])
```

### Reflection code spotlight

```java
Class<?> employeeClass = employee.getClass();

Field[] fields = employeeClass.getDeclaredFields();

Constructor<?>[] constructors =
    employeeClass.getDeclaredConstructors();

Method[] methods = employeeClass.getDeclaredMethods();
```

---

## 📁 PROJECT STRUCTURE

```text
LAMBDAFORGE/
│
├── 01_Calculator_Lambda/
│   └── CalculatorLambda.java
│
├── 02_String_Case_Conversion/
│   └── StringCaseConversion.java
│
├── 03_Remove_Duplicate_Characters/
│   └── RemoveDuplicateCharacters.java
│
├── 04_Employee_Object_Reflection/
│   └── EmployeeReflection.java
│
└── README.md
```

---

## ▶️ EXECUTION GUIDE

**Prerequisite:** Java JDK 8 or later.

Compile and execute each program independently.

```bash
# Calculator
javac CalculatorLambda.java
java CalculatorLambda

# String Case Conversion
javac StringCaseConversion.java
java StringCaseConversion

# Duplicate Character Removal
javac RemoveDuplicateCharacters.java
java RemoveDuplicateCharacters

# Employee Reflection
javac EmployeeReflection.java
java EmployeeReflection
```

---

## 🧠 CONCEPTS EXPLORED

| Java Concept | Application |
|---|---|
| Functional Interface | Calculator, StringProcessor |
| Lambda Expression | Arithmetic and string operations |
| Function Interface | Duplicate character removal |
| LinkedHashSet | Maintaining unique characters in order |
| Reflection API | Runtime class inspection |
| Class | Employee object |
| getDeclaredFields() | Field inspection |
| getDeclaredConstructors() | Constructor inspection |
| getDeclaredMethods() | Method inspection |

---

## 🌌 THE LEARNING JOURNEY

```mermaid
flowchart LR
    A["Functional Interface"] --> B["Lambda Expressions"]
    B --> C["String Processing"]
    C --> D["Object Reflection"]
    D --> E(["Java Mastery"])
```

---

<div align="center">

### ✦ BUILT TO UNDERSTAND. DESIGNED TO EXPLORE. ✦

![Typing SVG](https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=20&duration=3000&pause=800&color=06B6D4&center=true&vCenter=true&width=650&lines=Every+expression+has+a+purpose.;Every+object+has+a+structure.;Keep+learning.+Keep+building.)

**HANSIKA B. M**

[GitHub](https://github.com/Hansikamanikandan)

*Beyond syntax. Into functional thinking.*

</div>
