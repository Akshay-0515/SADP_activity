package abstractfactory.evaluators;

public class GATEFillinEval implements FillinEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE Main FILLIN question.");
    }
}