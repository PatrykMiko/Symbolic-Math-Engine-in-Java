package org.example;

/**
 * Represents the exponential function: e^(arg).
 */
public class Exp extends Node {
    Node arg;

    Exp(Node arg){
        this.arg = arg;
    }

    @Override
    double evaluate() {
        return Math.exp(arg.evaluate());
    }

    int getArgumentsCount(){
        return 1;
    }

    @Override
    Node diff(Variable var) {
        // Applies the Chain Rule: d/dx [e^f(x)] = e^f(x) * f'(x)
        return new Prod(new Exp(arg), arg.diff(var));
    }

    boolean isZero(){
        return false; // e^x is never exactly zero for real numbers
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        if(sign < 0) b.append("-");
        b.append("e");
        b.append("^");
        b.append(arg.toString());
        return b.toString();
    }
}
