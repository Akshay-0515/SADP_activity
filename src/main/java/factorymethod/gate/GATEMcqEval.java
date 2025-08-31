package factorymethod.gate;

import factorymethod.Evaluator;

public class GATEMcqEval implements Evaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE Main MCQ question.");
    }
}