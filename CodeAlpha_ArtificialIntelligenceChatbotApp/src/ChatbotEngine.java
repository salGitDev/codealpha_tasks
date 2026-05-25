public class ChatbotEngine {

    private NLPProcessor nlpProcessor;

    private ResponseManager responseManager;

    public ChatbotEngine() {

        nlpProcessor = new NLPProcessor();

        responseManager = new ResponseManager();
    }

    public String getBotReply(String message) {

        String processedMessage =
                nlpProcessor.processText(message);

        if (processedMessage.contains("hello")) {
            return responseManager.getResponse("hello");
        }

        else if (processedMessage.contains("hi")) {
            return responseManager.getResponse("hi");
        }

        else if (processedMessage.contains("java")) {
            return responseManager.getResponse("java");
        }

        else if (processedMessage.contains("oop")) {
            return responseManager.getResponse("oop");
        }

        else if (processedMessage.contains("bye")) {
            return responseManager.getResponse("bye");
        }

        return responseManager.getResponse("default");
    }
}