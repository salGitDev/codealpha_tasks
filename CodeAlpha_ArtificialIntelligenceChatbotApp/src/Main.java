import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {

    public static void main(String[] args) throws Exception {

        HttpServer server =
                HttpServer.create(
                        new InetSocketAddress(8080),
                        0
                );

        server.createContext(
                "/chat",
                new ChatHandler()
        );

        server.setExecutor(null);

        server.start();

        System.out.println(
                "Server started at http://localhost:8080"
        );
    }

    static class ChatHandler implements HttpHandler {

        private ChatbotEngine chatbot =
                new ChatbotEngine();

        @Override
        public void handle(HttpExchange exchange)
                throws IOException {

            String query =
                    exchange.getRequestURI().getQuery();

            String userMessage = "";

            if (query != null && query.startsWith("message=")) {

                userMessage =
                        query.substring(8);

                userMessage =
                        userMessage.replace("%20", " ");
            }

            String response =
                    chatbot.getBotReply(userMessage);

            exchange.getResponseHeaders().add(
                    "Access-Control-Allow-Origin",
                    "*"
            );

            exchange.sendResponseHeaders(
                    200,
                    response.getBytes().length
            );

            OutputStream os =
                    exchange.getResponseBody();

            os.write(response.getBytes());

            os.close();
        }
    }
}