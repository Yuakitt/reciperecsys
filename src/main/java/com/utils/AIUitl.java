package com.utils;

import com.volcengine.ark.runtime.model.completion.chat.ChatCompletionRequest;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessage;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessageRole;
import com.volcengine.ark.runtime.service.ArkService;

import java.util.ArrayList;
import java.util.List;

public class AIUitl {

    public static String getResponse(String question) {
        String apiKey = "7a2d6575-8a30-408d-928e-dbd91e0268e7";
        ArkService service = new ArkService(apiKey);
        System.out.println("\n----- standard request -----");
        final List<ChatMessage> messages = new ArrayList<>();
        final ChatMessage systemMessage = ChatMessage.builder().role(ChatMessageRole.SYSTEM).content("你是食谱推荐方面的专家").build();
        final ChatMessage userMessage = ChatMessage.builder().role(ChatMessageRole.USER).content(question+",简略回答，一定不超过100字").build();
        messages.add(systemMessage);
        messages.add(userMessage);

        ChatCompletionRequest chatCompletionRequest = ChatCompletionRequest.builder()
                .model("ep-20251105134457-7gz6v")
                .messages(messages)
                .build();
        StringBuilder result = new StringBuilder();
        service.createChatCompletion(chatCompletionRequest).getChoices().forEach(choice -> result.append(choice.getMessage().getContent()));

        System.out.println(result);
        // shutdown service
        service.shutdownExecutor();
        return result.toString();
    }
}
