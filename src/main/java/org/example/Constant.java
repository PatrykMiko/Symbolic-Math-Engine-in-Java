package org.example;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Represents a numerical constant in the expression tree.
 */
public class Constant extends Node {
    double value;

    Constant(double value){
        this.sign = value < 0 ? -1 : 1;
        this.value = value < 0 ? -value : value;
    }

    @Override
    double evaluate() {
        return sign * value;
    }

    @Override
    Node diff(Variable var) {
        // The derivative of any constant is always 0
        return new Constant(0);
    }

    boolean isZero(){
        return value == 0;
    }

    @Override
    public String toString() {
        String sgn = sign < 0 ? "-" : "";
        DecimalFormat format = new DecimalFormat("0.#####", new DecimalFormatSymbols(Locale.US));
        if (sign < 0){
            return "(" + sgn + format.format(value) + ")";
        } else {
            return sgn + format.format(value);
        }
    }
}
