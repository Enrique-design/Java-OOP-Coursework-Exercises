# Java OOP Coursework Exercises

A small portfolio collection of Java exercises completed as part of introductory object-oriented programming coursework. The examples focus on core Java concepts and are kept independent so each can be compiled and run separately.

## Included exercises

| Exercise | Main concepts |
|---|---|
| `WriteTheIterativeVersion` | Recursion, iteration, methods and return values |
| `CountOverLimit` | Arrays, loops, conditionals and counting |
| `MoveTest` | Object references, mutation and null checks using `Point` |
| `Parcel` and `DispatchDriver` | Classes, constructors, encapsulation, validation, arrays of objects and delivery status |

## Project structure

```text
Java-OOP-Coursework-Exercises/
├── README.md
├── .gitignore
└── src/
    └── main/
        └── java/
            ├── DispatchDriver.java
            └── com/mycompany/
                ├── countoverlimit/CountOverLimit.java
                ├── movetest/MoveTest.java
                ├── parcel/Parcel.java
                └── writetheiterativeversion/WriteTheIterativeVersion.java
```

## Requirements

- Java Development Kit (JDK) 8 or later
- No third-party dependencies

## Compile

Run these commands from the repository root.

**Windows PowerShell:**

```powershell
$files = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force out | Out-Null
javac -d out $files
```

**macOS / Linux:**

```bash
mkdir -p out
javac -d out $(find src/main/java -name "*.java")
```

## Run an exercise

```bash
java -cp out com.mycompany.writetheiterativeversion.WriteTheIterativeVersion
java -cp out com.mycompany.countoverlimit.CountOverLimit
java -cp out com.mycompany.movetest.MoveTest
java -cp out DispatchDriver
```

## Notes

This is a supporting coursework collection rather than a standalone production application. It demonstrates foundational Java programming and object-oriented techniques. The Siyafunda Community Library Management System is the larger Java application in this portfolio.
