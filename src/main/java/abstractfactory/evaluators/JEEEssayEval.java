package abstractfactory.evaluators;

public class JEEEssayEval implements EssayEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE Main ESSAY question.");
    }
}