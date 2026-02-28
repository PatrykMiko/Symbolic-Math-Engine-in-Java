package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an n-ary multiplication operation.
 */
public class Prod extends Node {
    List<Node> args = new ArrayList<>();

    Prod(){}

    Prod(Node n1){ args.add(n1); }

    Prod(double c){ args.add(new Constant(c)); }

    Prod(Node n1, Node n2){
        args.add(n1);
        args.add(n2);
    }

    Prod(double c, Node n){
        args.add(new Constant(c));
        args.add(n);
    }

    public Prod(List<Node> nonZeroArgs) {
        args = nonZeroArgs;
    }

    /**
     * Factory method that simplifies the product, handling multiplication by zero.
     */
    public static Node create(List<Node> args) {
        List<Node> nonZeroArgs = new ArrayList<>();
        for (Node n : args) {
            if (n.isZero()) {
                return new Constant(0); // Any product with 0 is 0
            }
            nonZeroArgs.add(n);
        }
        if (nonZeroArgs.isEmpty()) return new Constant(1);
        if (nonZeroArgs.size() == 1) return nonZeroArgs.get(0);

        return new Prod(nonZeroArgs);
    }

    Prod mul(Node n){
        args.add(n);
        return this;
    }

    Prod mul(double c){
        args.add(new Constant(c));
        return this;
    }

    @Override
    double evaluate() {
        double result = 1;
        for(Node n : args){
            result *= n.evaluate();
        }
        return sign * result;
    }

    int getArgumentsCount(){
        return args.size();
    }

    @Override
    Node diff(Variable var) {
        // Applies generalized Product Rule: (uvw)' = u'vw + uv'w + uvw'
        List<Node> sumArgs = new ArrayList<>();
        for(int i = 0; i < args.size(); i++){
            List<Node> prodArgs = new ArrayList<>();
            for(int j = 0; j < args.size(); j++){
                if(i != j) {
                    prodArgs.add(args.get(j));
                }
            }
            prodArgs.add(args.get(i).diff(var));
            sumArgs.add(Prod.create(prodArgs));
        }
        return Sum.create(sumArgs);
    }

    boolean isZero(){
        for (Node n : args) {
            if (n.isZero()) return true;
        }
        return false;
    }

    public String toString(){
        StringBuilder b = new StringBuilder();
        if(sign < 0) b.append("-");
        for(Node n : args){
            b.append(n.toString());
            if(n != args.get(args.size()-1)){
                b.append("*");
            }
        }
        return b.toString();
    }

    @Override
    void simplify() {
        // Basic constant folding
        double prod = 1;
        List<Node> newArgs = new ArrayList<>();

        for (Node n : args) {
            n.simplify();

            if (n instanceof Constant c) {
                prod *= c.evaluate();
            } else if (n instanceof Prod p) {
                newArgs.addAll(p.args); // Flatten nested products
            } else {
                newArgs.add(n);
            }
        }

        if (prod == 0) {
            args = List.of(new Constant(0));
            return;
        }

        if (prod != 1 || newArgs.isEmpty()) {
            newArgs.add(0, new Constant(prod)); // Move constants to the front
        }

        args = newArgs;
    }
}