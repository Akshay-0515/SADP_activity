package abstractfactory.factories;

import abstractfactory.evaluators.*;

public interface EvaluatorFactory {
    McqEvaluator createMcqEvaluator();
    FillinEvaluator createFillinEvaluator();
    EssayEvaluator createEssayEvaluator();
    TrueFalseEvaluator createTrueFalseEvaluator();
}