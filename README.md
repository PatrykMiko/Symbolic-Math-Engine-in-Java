# Symbolic Math Engine in Java

![Java](https://img.shields.io/badge/Java-11%2B-ED8B00?style=for-the-badge&logo=java&logoColor=white)

A lightweight, object-oriented engine for building, evaluating, and symbolically differentiating mathematical expressions. 

## Overview
This project goes beyond standard numerical calculators by implementing an **Abstract Syntax Tree (AST)**  to process math equations symbolically. It evaluates complex expressions dynamically and calculates precise analytical derivatives using classical calculus rules (Chain Rule, Product Rule).

## Core Architecture
The system is built heavily around the **Composite Design Pattern**. 
* The abstract `Node` class represents any part of an equation (a number, a variable, or an operation).
* Leaf nodes: `Constant`, `Variable`.
* Composite nodes (Operations): `Sum`, `Prod`, `Power`, `Sin`, `Cos`, `Exp`.

This architecture allows complex mathematical functions to be treated uniformly as a single hierarchical tree, making tree-traversal algorithms like symbolic differentiation incredibly elegant.

## Features

### 1. Expression Building & Evaluation
Dynamically construct mathematical functions and evaluate them for specific variable assignments.

```java
Variable x = new Variable("x");
// f(x) = 2.1x^3 + x^2 - 2x + 7
Node exp = new Sum()
        .add(2.1, new Power(x, 3))
        .add(new Power(x, 2))
        .add(-2, x)
        .add(7);

x.setValue(2.0);
double result = exp.evaluate(); // Calculates f(2)
