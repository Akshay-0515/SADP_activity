package org.example;

import abstractfactory.factories.*;
import abstractfactory.evaluators.*;

public class FlexibilityDemo {
    public static void main(String[] args) {
        System.out.println("FLEXIBILITY DEMONSTRATION - JAVA");
        System.out.println("========================================");

        System.out.println("\n1. Adding a new exam type (NEET) to Abstract Factory:");
        System.out.println("   - Create one new factory class implementing EvaluatorFactory");
        System.out.println("   - Compiler ensures all methods are implemented");
        System.out.println("   - All question types automatically supported");

        // Demonstrate adding NEET evaluators
        NEETEvaluatorFactory neetFactory = new NEETEvaluatorFactory();
        McqEvaluator mcqEval = neetFactory.createMcqEvaluator();
        mcqEval.evaluate("Option-B");

        System.out.println("\n2. Adding NEET to Factory Method would require:");
        System.out.println("   - Creating separate NEET factory class");
        System.out.println("   - Modifying main grading system switch statement");
        System.out.println("   - No compile-time guarantee of completeness");

        System.out.println("\n3. Adding a new question type (CODING) to Abstract Factory:");
        System.out.println("   - Add abstract method to EvaluatorFactory interface");
        System.out.println("   - Compiler forces implementation in all concrete factories");
        System.out.println("   - Compile-time guarantee of consistency");

        System.out.println("\n4. Adding CODING to Factory Method would require:");
        System.out.println("   - Modifying each factory's createEvaluator method");
        System.out.println("   - No compile-time guarantee of completeness");
        System.out.println("   - Higher chance of missing implementations");
    }
}

// Example NEET implementation for Abstract Factory
class NEETMcqEval implements McqEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per NEET Main MCQ question.");
    }
}

class NEETFillinEval implements FillinEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per NEET Main FILLIN question.");
    }
}

class NEETEssayEval implements EssayEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per NEET Main ESSAY question.");
    }
}

class NEETTrueFalseEval implements TrueFalseEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per NEET Main TRUEFALSE question.");
    }
}

class NEETEvaluatorFactory implements EvaluatorFactory {
    @Override
    public McqEvaluator createMcqEvaluator() {
        return new NEETMcqEval();
    }

    @Override
    public FillinEvaluator createFillinEvaluator() {
        return new NEETFillinEval();
    }

    @Override
    public EssayEvaluator createEssayEvaluator() {
        return new NEETEssayEval();
    }

    @Override
    public TrueFalseEvaluator createTrueFalseEvaluator() {
        return new NEETTrueFalseEval();
    }
}