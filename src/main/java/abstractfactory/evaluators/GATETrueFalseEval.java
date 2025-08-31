package abstractfactory.evaluators;

public class GATETrueFalseEval implements TrueFalseEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE Main TRUEFALSE question.");
    }
}