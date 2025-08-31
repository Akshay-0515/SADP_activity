package factorymethod.jee;

import factorymethod.Evaluator;

public class JEEFillinEval implements Evaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE Main FILLIN question.");
    }
}