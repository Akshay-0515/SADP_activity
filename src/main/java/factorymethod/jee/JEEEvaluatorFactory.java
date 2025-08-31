package factorymethod.jee;

import factorymethod.Evaluator;

public class JEEEvaluatorFactory {
    public static Evaluator createEvaluator(String questionType) {
        return switch (questionType.toUpperCase()) {
            case "MCQ" -> new JEEMcqEval();
            case "FILLIN" -> new JEEFillinEval();
            case "ESSAY" -> new JEEEssayEval();
            case "TRUEFALSE" -> new JEETrueFalseEval();
            default -> throw new IllegalArgumentException("Unknown question type: " + questionType);
        };
    }
}