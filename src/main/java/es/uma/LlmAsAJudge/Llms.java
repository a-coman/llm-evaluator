package es.uma.LlmAsAJudge;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
// import dev.langchain4j.model.openai.OpenAiTokenCountEstimator;
// import dev.langchain4j.memory.ChatMemory;
// import dev.langchain4j.memory.chat.TokenWindowChatMemory;
import dev.langchain4j.service.AiServices;
import io.github.cdimascio.dotenv.Dotenv;

public class Llms {
    public static final int MAX_TOKENS = 400000;

    public static ChatModel getModel(Model model) {
        return getModel(model, null);
    }

    /**
     * @param openRouterProvider OpenRouter provider slug to pin (e.g. "google-ai-studio"), without fallbacks to
     *                           other providers. Null keeps OpenRouter's default routing.
     */
    public static ChatModel getModel(Model model, String openRouterProvider) {
        Dotenv dotenv = Dotenv.load();

        if (model == Model.TEST) {
            // Return Gemini model for testing
            return GoogleAiGeminiChatModel.builder()
                .apiKey(dotenv.get("GEMINI_KEY"))
                .maxOutputTokens(null) // Limit for testing
                .modelName(model.getModelName())
                .logRequestsAndResponses(true)
                .listeners(List.of(new Listener()))
                .maxRetries(10)
                .timeout(Duration.ofSeconds(180))
                .build();
        } else {
            // TODO: Check as other models might use different parameters, temp, top_p, etc. and here we are using OpenAi defaults.
            // Return OpenRouter model for other models
            return OpenAiChatModel.builder()
                .apiKey(dotenv.get("OPENROUTER_API_KEY"))
                .baseUrl("https://openrouter.ai/api/v1")
                .modelName(model.getModelName())
                .logRequests(true)
                .logResponses(true)
                .listeners(List.of(new Listener()))
                .maxRetries(10)
                .timeout(Duration.ofSeconds(180))
                .temperature(model.getTemperature())
                .maxTokens(model.getMaxTokens())
                .customParameters(openRouterProvider == null ? null
                        : Map.of("provider", Map.of(
                                "order", List.of(openRouterProvider),
                                "allow_fallbacks", false)))
                .build();
        }
        
    }

    public static <T> T getAgent(Class<T> agent, Model model) {
        return getAgent(agent, model, null);
    }

    public static <T> T getAgent(Class<T> agent, Model model, String openRouterProvider) {
        Listener.setCurrentAgent(agent.getSimpleName());
        // No need for chatmemory
        // ChatMemory memory = TokenWindowChatMemory.withMaxTokens(MAX_TOKENS, new OpenAiTokenCountEstimator("gpt-5"));
        return AiServices.builder(agent)
                .chatModel(getModel(model, openRouterProvider))
                //.chatMemory(memory)
                .build();
    }
}
