package abstractfactory.factories;

import abstractfactory.evaluators.*;

public class JEEEvaluatorFactory implements EvaluatorFactory {
    @Override
    public McqEvaluator createMcqEvaluator() {
        return new JEEMcqEval();
    }
    
    @Override
    public FillinEvaluator createFillinEvaluator() {
        return new JEEFillinEval();
    }
    
    @Override
    public EssayEvaluator createEssayEvaluator() {
        return new JEEEssayEval();
    }
    
    @Override
    public TrueFalseEvaluator createTrueFalseEvaluator() {
        return new JEETrueFalseEval();
    }
}