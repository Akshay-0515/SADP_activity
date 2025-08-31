public class Main {
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("FACTORY PATTERN ASSIGNMENT - GRADING SOFTWARE (JAVA)");
        System.out.println("============================================================");

        // Sample responses (4 hard-coded responses for each exam type)
        String[][] sampleResponses = {
                // GATE responses
                {"GATE", "MCQ", "Option-A"},
                {"GATE", "FILLIN", "polymorphism"},
                {"GATE", "ESSAY", "Design patterns provide reusable solutions..."},
                {"GATE", "TRUEFALSE", "True"},

                // JEE responses
                {"JEE", "MCQ", "Option-C"},
                {"JEE", "FILLIN", "inheritance"},
                {"JEE", "ESSAY", "Object-oriented programming principles..."},
                {"JEE", "TRUEFALSE", "False"}
        };

        System.out.println("\n1. FACTORY METHOD PATTERN IMPLEMENTATION");
        System.out.println("--------------------------------------------------");

        factorymethod.GradingSystem fmSystem = new factorymethod.GradingSystem();
        System.out.println("Evaluating responses using Factory Method pattern:");
        fmSystem.evaluateMultipleResponses(sampleResponses);

        System.out.println("\n2. ABSTRACT FACTORY PATTERN IMPLEMENTATION");
        System.out.println("--------------------------------------------------");

        abstractfactory.GradingSystem afSystem = new abstractfactory.GradingSystem();
        System.out.println("Evaluating responses using Abstract Factory pattern:");
        afSystem.evaluateMultipleResponses(sampleResponses);

        System.out.println("\n" + "============================================================");
        System.out.println("COMPARISON ANALYSIS");
        System.out.println("============================================================");

        System.out.println("\n1. FLEXIBILITY / EXTENSIBILITY:");
        System.out.println("   Abstract Factory Pattern provides MORE flexibility because:");
        System.out.println("   - It groups related products (evaluators) into families");
        System.out.println("   - Adding a new exam type requires creating one factory class");
        System.out.println("   - Better encapsulation of product creation logic");
        System.out.println("   - Compile-time type safety with interfaces");

        System.out.println("\n2. LOCALIZATION OF CHANGES:");
        System.out.println("   Abstract Factory Pattern results in LESSER build and testing effort because:");
        System.out.println("   - Changes to evaluation logic are localized within specific factory classes");
        System.out.println("   - Adding new question types requires changes only in the abstract factory interface");
        System.out.println("   - Better separation of concerns between different exam types");
        System.out.println("   - Reduced coupling between client code and concrete evaluator classes");
    }
}