package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an n-ary addition operation.
 * Holds multiple sub-nodes that are summed together.
 */
public class Sum extends Node {

    List<Node> args = new ArrayList<>();

    Sum(){}

    Sum(Node n1, Node n2){
        args.add(n1);
        args.add(n2);
    }

    public Sum(List<Node> nonZeroArgs) {
        args = nonZeroArgs;
    }

    /**
     * Factory method that automatically simplifies the sum by dropping zero nodes.
     */
    public static Node create(List<Node> args) {
        List<Node> nonZeroArgs = new ArrayList<>();
        for (Node n : args) {
            if (!n.isZero()) {
                nonZeroArgs.add(n);
            }
        }
        if (nonZeroArgs.isEmpty()) {
            return new Constant(0);
        }
        if (nonZeroArgs.size() == 1) {
            return nonZeroArgs.get(0);
        }
        return new Sum(nonZeroArgs);
    }

    Sum add(Node n){
        args.add(n);
        return this;
    }

    Sum add(double c){
        args.add(new Constant(c));
        return this;
    }

    Sum add(double c, Node n) {
        Node mul = new Prod(c, n);
        args.add(mul);
        return this;
    }

    @Override
    double evaluate() {
        double result = 0;
        for(Node n : args){
            result += n.evaluate();
        }
        return sign * result;
    }

    int getArgumentsCount(){
        return args.size();
    }

    @Override
    Node diff(Variable var) {
        // Derivative of a sum is the sum of derivatives: (u + v)' = u' + v'
        List<Node> diffArgs = new ArrayList<>();
        for(Node n : args){
            diffArgs.add(n.diff(var));
        }
        return Sum.create(diffArgs);
    }

    @Override
    boolean isZero(){
        if (args.isEmpty()) return true;
        for (Node n : args) {
            if (!n.isZero()) {
                return false;
            }
        }
        return true;
    }

    public String toString(){
        StringBuilder b = new StringBuilder();
        for(Node n : args){
            b.append(n.toString());
            if(n != args.get(args.size()-1)){
                b.append(" + ");
            }
        }
        return b.toString();
    }

    @Override
    void simplify() {
        // Basic constant folding: groups all constants into a single sum
        double sum = 0;
        List<Node> newArgs = new ArrayList<>();

        for (Node n : args) {
            n.simplify();

            if (n instanceof Constant c) {
                sum += c.evaluate();
            } else if (n instanceof Sum s) {
                newArgs.addAll(s.args); // Flatten nested sums
            } else {
                newArgs.add(n);
            }
        }

        if (sum != 0 || newArgs.isEmpty()) {
            newArgs.add(new Constant(sum));
        }

        args = newArgs;
    }
}

