package org.example;

/**
 * Represents a mathematical variable (e.g., 'x', 'y') in the expression.
 */
public class Variable extends Node {
    String name;
    Double value;

    Variable(String name){
        this.name = name;
    }

    void setValue(double d){
        value = d;
        value = d < 0 ? -value : value;
        sign = d < 0 ? -1 : 1;
    }

    @Override
    double evaluate() {
        return sign * value;
    }

    @Override
    Node diff(Variable var) {
        // dx/dx = 1, dy/dx = 0 (Partial derivative logic)
        if(var.name.equals(name)) return new Constant(sign);
        else return new Constant(0);
    }

    boolean isZero(){
        return false;
    }

    @Override
    public String toString() {
        String sgn = sign < 0 ? "-" : "";
        if (sign < 0){
            return "(" + sgn + name + ")";
        } else {
            return sgn + name;
        }
    }
}
