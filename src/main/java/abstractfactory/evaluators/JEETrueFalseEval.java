package abstractfactory.evaluators;

public class JEETrueFalseEval implements TrueFalseEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE Main TRUEFALSE question.");
    }
}