package abstractfactory.evaluators;

public class JEEFillinEval implements FillinEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE Main FILLIN question.");
    }
}