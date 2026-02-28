package org.example;

/**
 * Represents a power operation: (arg)^p.
 */
public class Power extends Node {
    double p;
    Node arg;

    Power(Node n, double p){
        arg = n;
        this.p = p;
    }

    @Override
    double evaluate() {
        double argVal = arg.evaluate();
        return Math.pow(argVal, p);
    }

    int getArgumentsCount(){
        return 1;
    }

    @Override
    Node diff(Variable var) {
        // Applies the Chain Rule: d/dx [f(x)^p] = p * f(x)^(p-1) * f'(x)
        Prod r = new Prod(sign * p, new Power(arg, p - 1));
        r.mul(arg.diff(var));
        return r;
    }

    boolean isZero(){
        return arg.isZero();
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder();
        if(sign < 0) b.append("-");
        b.append(arg.toString());
        b.append("^");
        b.append(new Constant(p));
        return b.toString();
    }
}