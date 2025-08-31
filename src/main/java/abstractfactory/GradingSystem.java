package abstractfactory;

import abstractfactory.factories.*;
import abstractfactory.evaluators.*;
import java.util.HashMap;
import java.util.Map;

public class GradingSystem {
    private Map<String, EvaluatorFactory> factories;
    
    public GradingSystem() {
        factories = new HashMap<>();
        factories.put("GATE", new GATEEvaluatorFactory());
        factories.put("JEE", new JEEEvaluatorFactory());
    }
    
    private Object getEvaluator(String examType, String questionType) {
        EvaluatorFactory factory = factories.get(examType.toUpperCase());
        if (factory == null) {
            throw new IllegalArgumentException("Unknown exam type: " + examType);
        }
        
        switch (questionType.toUpperCase()) {
            case "MCQ":
                return factory.createMcqEvaluator();
            case "FILLIN":
                return factory.createFillinEvaluator();
            case "ESSAY":
                return factory.createEssayEvaluator();
            case "TRUEFALSE":
                return factory.createTrueFalseEvaluator();
            default:
                throw new IllegalArgumentException("Unknown question type: " + questionType);
        }
    }
    
    public void evaluateResponse(String examType, String questionType, String response) {
        Object evaluator = getEvaluator(examType, questionType);
        
        // Call evaluate method based on evaluator type
        if (evaluator instanceof McqEvaluator) {
            ((McqEvaluator) evaluator).evaluate(response);
        } else if (evaluator instanceof FillinEvaluator) {
            ((FillinEvaluator) evaluator).evaluate(response);
        } else if (evaluator instanceof EssayEvaluator) {
            ((EssayEvaluator) evaluator).evaluate(response);
        } else if (evaluator instanceof TrueFalseEvaluator) {
            ((TrueFalseEvaluator) evaluator).evaluate(response);
        }
    }
    
    public void evaluateMultipleResponses(String[][] responses) {
        for (String[] response : responses) {
            evaluateResponse(response[0], response[1], response[2]);
        }
    }
}