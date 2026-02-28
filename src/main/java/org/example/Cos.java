package org.example;

/**
 * Represents the Cosine trigonometric function: cos(arg).
 */
public class Cos extends Node {
    Node arg;

    Cos(Node arg){
        this.arg = arg;
    }

    @Override
    double evaluate() {
        return Math.cos(arg.evaluate());
    }

    int getArgumentsCount(){
        return 1;
    }

    @Override
    Node diff(Variable var) {
        // Applies the Chain Rule: d/dx [cos(f(x))] = -sin(f(x)) * f'(x)
        return new Prod(
                new Constant(-1),
                new Prod(new Sin(arg), arg.diff(var))
        );
    }

    boolean isZero(){
        return false; // Edge cases like cos(pi/2) are best handled during simplification
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        if(sign < 0) b.append("-");
        b.append("cos");
        b.append("(");
        b.append(arg.toString());
        b.append(")");
        return b.toString();
    }
}