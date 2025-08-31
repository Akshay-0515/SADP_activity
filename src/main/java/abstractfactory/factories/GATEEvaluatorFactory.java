package abstractfactory.factories;

import abstractfactory.evaluators.*;

public class GATEEvaluatorFactory implements EvaluatorFactory {
    @Override
    public McqEvaluator createMcqEvaluator() {
        return new GATEMcqEval();
    }
    
    @Override
    public FillinEvaluator createFillinEvaluator() {
        return new GATEFillinEval();
    }
    
    @Override
    public EssayEvaluator createEssayEvaluator() {
        return new GATEEssayEval();
    }
    
    @Override
    public TrueFalseEvaluator createTrueFalseEvaluator() {
        return new GATETrueFalseEval();
    }
}