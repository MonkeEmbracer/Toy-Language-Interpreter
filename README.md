# 🧠 Toy Language Interpreter (Java)

A Java interpreter for a small 'toy' programming language, built to emulate interpreter architecture and core runtime concepts (statements, expressions, program states, execution flow).

## 🧭 Overview
This project implements an interpreter that executes small programs written in a toy language. Its implementation is on a model-driven layered architecture (model -> repository -> controller -> view). It is designed as a learning project for language execution concepts such as:
- program state & execution stack
- symbol table / environment
- heap-like storage
- step-by-step statement execution
- garbage collection

## 🛠️ Requirements
- Java 17+
- IntelliJ IDEA recommended (but likely works with any Java IDE)

## ▶️ Setup & Run
1. Open the repository as a project in **IntelliJ**
2. Make sure the Project SDK is set (File -> Project Structure -> Project SDK)
3. Locate and run the program at the main entry point in `src/view/Interpreter.java`, OR use the predefined IntelliJ configuration
