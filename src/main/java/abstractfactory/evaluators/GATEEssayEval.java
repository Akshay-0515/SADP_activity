package abstractfactory.evaluators;

public class GATEEssayEval implements EssayEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE Main ESSAY question.");
    }
}