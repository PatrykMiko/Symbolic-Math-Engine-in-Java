package org.example;

/**
 * Base component of the Abstract Syntax Tree (AST) for mathematical expressions.
 * Implements the Composite design pattern, allowing complex equations to be
 * treated uniformly as a single Node.
 */
abstract public class Node {
    int sign = 1;

    Node minus(){
        sign = -1;
        return this;
    }

    Node plus(){
        sign = 1;
        return this;
    }

    int getSign(){
        return sign;
    }

    /**
     * Calculates the numerical value of the expression tree at this node.
     */
    abstract double evaluate();

    public String toString(){
        return "";
    }

    int getArgumentsCount(){
        return 0;
    }

    /**
     * Computes the symbolic derivative of this node with respect to a given variable.
     * @param var The variable to differentiate against (e.g., dx, dy)
     * @return A new Node representing the analytical derivative.
     */
    abstract Node diff(Variable var);

    abstract boolean isZero();

    /**
     * Performs basic algebraic simplification (e.g., constant folding).
     */
    void simplify(){}
}