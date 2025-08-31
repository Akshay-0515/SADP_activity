package factorymethod;

import factorymethod.gate.GATEEvaluatorFactory;
import factorymethod.jee.JEEEvaluatorFactory;

public class GradingSystem {

    public void evaluateResponse(String examType, String questionType, String response) {
        Evaluator evaluator = null;

        switch (examType.toUpperCase()) {
            case "GATE":
                evaluator = GATEEvaluatorFactory.createEvaluator(questionType);
                break;
            case "JEE":
                evaluator = JEEEvaluatorFactory.createEvaluator(questionType);
                break;
            default:
                throw new IllegalArgumentException("Unknown exam type: " + examType);
        }

        evaluator.evaluate(response);
    }

    public void evaluateMultipleResponses(String[][] responses) {
        for (String[] response : responses) {
            evaluateResponse(response[0], response[1], response[2]);
        }
    }
}