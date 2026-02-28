package org.example;

/**
 * Represents the Sine trigonometric function.
 */
public class Sin extends Node {
    Node arg;

    Sin(Node arg){
        this.arg = arg;
    }

    @Override
    double evaluate() {
        return Math.sin(arg.evaluate());
    }

    int getArgumentsCount(){
        return 1;
    }

    @Override
    Node diff(Variable var) {
        // Chain rule: d/dx[sin(f(x))] = cos(f(x)) * f'(x)
        return new Prod(new Cos(arg), arg.diff(var));
    }

    boolean isZero(){
        return false; // Edge cases like sin(0) are ideally handled in simplify()
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        if(sign < 0) b.append("-");
        b.append("sin(").append(arg.toString()).append(")");
        return b.toString();
    }
}