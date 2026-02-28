package org.example;

import java.util.Locale;

/**
 * Entry point of the application.
 * Demonstrates the capabilities of the Symbolic Math Engine, including:
 * - Building complex Abstract Syntax Trees (AST)
 * - Evaluating mathematical expressions dynamically
 * - Calculating symbolic derivatives (both single and multivariable)
 */
public class Main {
    public static void main(String[] args) {
        buildAndPrint();
        buildAndEvaluate();
        defineCircle();
        diffPoly();
        diffCircle();
    }

    /**
     * Demonstrates how to build a polynomial expression: f(x) = 2.1x^3 + x^2 - 2x + 7
     */
    static void buildAndPrint(){
        Variable x = new Variable("x");
        Node exp = new Sum()
                .add(2.1, new Power(x, 3))
                .add(new Power(x, 2))
                .add(-2, x)
                .add(7);
        System.out.println(exp.toString());
    }

    /**
     * Demonstrates evaluating a polynomial for various values of x.
     */
    static void buildAndEvaluate() {
        Variable x = new Variable("x");
        Node exp = new Sum()
                .add(new Power(x, 3))
                .add(-2, new Power(x, 2))
                .add(-1, x)
                .add(2);

        // Evaluates f(x) for x in range [-5, 5)
        for (double v = -5; v < 5; v += 0.1) {
            x.setValue(v);
            System.out.printf(Locale.US, "f(%f)=%f\n", v, exp.evaluate());
        }
    }

    /**
     * Demonstrates multivariable evaluation by checking if random points
     * fall inside a defined circle equation: x^2 + y^2 + 8x + 4y + 16 < 0
     */
    static void defineCircle(){
        Variable x = new Variable("x");
        Variable y = new Variable("y");
        Node circle = new Sum()
                .add(new Power(x, 2))
                .add(new Power(y, 2))
                .add(8, x)
                .add(4, y)
                .add(16);
        System.out.println(circle.toString());

        int n = 0;
        // Find 100 random points inside the circle
        while(n != 100) {
            double xv = 100 * (Math.random() - .5);
            double yv = 100 * (Math.random() - .5);
            x.setValue(xv);
            y.setValue(yv);
            double fv = circle.evaluate();
            if (fv < 0) {
                System.out.print(String.format(Locale.US, "Point (%f,%f) is inside the circle %s", xv, yv, circle.toString()));
                System.out.println();
                n++;
            }
        }
    }

    /**
     * Demonstrates calculating the symbolic derivative of a polynomial
     * and simplifying the resulting expression.
     */
    static void diffPoly() {
        Variable x = new Variable("x");
        Node exp = new Sum()
                .add(2, new Power(x, 3))
                .add(new Power(x, 2))
                .add(-2, x)
                .add(7);
        System.out.print("exp=");
        exp.simplify();
        System.out.println(exp.toString());

        // Calculate d(exp)/dx
        Node d = exp.diff(x);
        System.out.print("d(exp)/dx=");
        d.simplify();
        System.out.println(d.toString());
    }

    /**
     * Demonstrates partial symbolic differentiation for a multivariable function.
     * Calculates both df/dx and df/dy independently.
     */
    static void diffCircle() {
        Variable x = new Variable("x");
        Variable y = new Variable("y");
        Node circle = new Sum()
                .add(new Power(x, 2))
                .add(new Power(y, 2))
                .add(8, x)
                .add(4, y)
                .add(16);
        System.out.print("f(x,y)=");
        circle.simplify();
        System.out.println(circle.toString());

        // Partial derivative with respect to x
        Node dx = circle.diff(x);
        dx.simplify();
        System.out.print("d f(x,y)/dx=");
        System.out.println(dx.toString());

        // Partial derivative with respect to y
        System.out.print("d f(x,y)/dy=");
        Node dy = circle.diff(y);
        dy.simplify();
        System.out.println(dy.toString());
    }
}