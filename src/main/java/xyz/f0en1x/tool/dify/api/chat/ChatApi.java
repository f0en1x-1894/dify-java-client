package xyz.f0en1x.tool.dify.api.chat;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import xyz.f0en1x.tool.dify.model.chat.chat.ChatCompletionResponse;
import xyz.f0en1x.tool.dify.model.chat.chat.ChatRequest;
import xyz.f0en1x.tool.dify.model.chat.chat.StopChatMessageGenerationRequest;
import xyz.f0en1x.tool.dify.model.chat.chat.SuggestedQuestionsResponse;
import xyz.f0en1x.tool.dify.model.chat.common.StopChatMessageGeneration200Response;

public interface ChatApi {
  /**
   * Next Suggested Questions
   * Get next questions suggestions for the current message.
   * @param messageId Message ID. (required)
   * @param user User identifier. **Note**: The Service API does not share conversations created by the WebApp. Conversations created through the API are isolated from those created in the WebApp interface. (required)
   * @return Call&lt;SuggestedQuestionsResponse&gt;
   */
  @GET("messages/{message_id}/suggested")
  Call<SuggestedQuestionsResponse> getSuggestedQuestions(
    @Path("message_id") String messageId, @Query("user") String user
  );

  /**
   * Next Suggested Questions
   * Get next questions suggestions for the current message.
   * @param messageId Message ID. (required)
   * @param user User identifier. **Note**: The Service API does not share conversations created by the WebApp. Conversations created through the API are isolated from those created in the WebApp interface. (required)
   * @return Call&lt;SuggestedQuestionsResponse&gt;
   */
  @GET("messages/{message_id}/suggested")
  Call<SuggestedQuestionsResponse> getSuggestedQuestions_0(
    @Path("message_id") String messageId, @Query("user") String user
  );

  /**
   * Send Chat Message
   * Send a request to the chat application.
   * @param chatRequest  (optional)
   * @return Call&lt;ChatCompletionResponse&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("chat-messages")
  Call<ChatCompletionResponse> sendChatMessage(
    @Body ChatRequest chatRequest
  );

  /**
   * Send Chat Message
   * Send a request to the chat application.
   * @param chatRequest  (optional)
   * @return Call&lt;ChatCompletionResponse&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("chat-messages")
  Call<ChatCompletionResponse> sendChatMessage_0(
    @Body ChatRequest chatRequest
  );

  /**
   * Stop Chat Message Generation
   * Stops a chat message generation task. Only supported in streaming mode.
   * @param taskId Task ID, can be obtained from the streaming chunk return of a &#x60;/chat-messages&#x60; request. (required)
   * @param stopChatMessageGenerationRequest  (optional)
   * @return Call&lt;StopChatMessageGeneration200Response&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("chat-messages/{task_id}/stop")
  Call<StopChatMessageGeneration200Response> stopChatMessageGeneration(
    @Path("task_id") String taskId, @Body StopChatMessageGenerationRequest stopChatMessageGenerationRequest
  );

  /**
   * Stop Chat Message Generation
   * Stops a chat message generation task. Only supported in streaming mode.
   * @param taskId Task ID, can be obtained from the streaming chunk return of a &#x60;/chat-messages&#x60; request. (required)
   * @param stopChatMessageGenerationRequest  (optional)
   * @return Call&lt;StopChatMessageGeneration200Response&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("chat-messages/{task_id}/stop")
  Call<StopChatMessageGeneration200Response> stopChatMessageGeneration_0(
    @Path("task_id") String taskId, @Body StopChatMessageGenerationRequest stopChatMessageGenerationRequest
  );

}
