package factorymethod.gate;

import factorymethod.Evaluator;

public class GATEEvaluatorFactory {
    public static Evaluator createEvaluator(String questionType) {
        return switch (questionType.toUpperCase()) {
            case "MCQ" -> new GATEMcqEval();
            case "FILLIN" -> new GATEFillinEval();
            case "ESSAY" -> new GATEEssayEval();
            case "TRUEFALSE" -> new GATETrueFalseEval();
            default -> throw new IllegalArgumentException("Unknown question type: " + questionType);
        };
    }
}