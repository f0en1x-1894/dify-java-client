package xyz.f0en1x.tool.dify.api.chat;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import xyz.f0en1x.tool.dify.model.chat.common.StopChatMessageGeneration200Response;
import xyz.f0en1x.tool.dify.model.chat.feedback.AppFeedbacksResponse;
import xyz.f0en1x.tool.dify.model.chat.feedback.MessageFeedbackRequest;

public interface FeedbackApi {
  /**
   * Get feedbacks of application
   * Get application&#39;s feedbacks.
   * @param page (optional) Pagination page number. Default: 1 (optional, default to 1)
   * @param limit (optional) Records per page. Default: 20 (optional, default to 20)
   * @return Call&lt;AppFeedbacksResponse&gt;
   */
  @GET("app/feedbacks")
  Call<AppFeedbacksResponse> getChatAppFeedbacks(
    @Query("page") Integer page, @Query("limit") Integer limit
  );

  /**
   * Get feedbacks of application
   * Get application&#39;s feedbacks.
   * @param page (optional) Pagination page number. Default: 1 (optional, default to 1)
   * @param limit (optional) Records per page. Default: 20 (optional, default to 20)
   * @return Call&lt;AppFeedbacksResponse&gt;
   */
  @GET("app/feedbacks")
  Call<AppFeedbacksResponse> getChatAppFeedbacks_0(
    @Query("page") Integer page, @Query("limit") Integer limit
  );

  /**
   * Message Feedback
   * End-users can provide feedback messages, facilitating application developers to optimize expected outputs.
   * @param messageId Message ID for which feedback is being provided. (required)
   * @param messageFeedbackRequest  (optional)
   * @return Call&lt;StopChatMessageGeneration200Response&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("messages/{message_id}/feedbacks")
  Call<StopChatMessageGeneration200Response> postChatMessageFeedback(
    @Path("message_id") String messageId, @Body MessageFeedbackRequest messageFeedbackRequest
  );

  /**
   * Message Feedback
   * End-users can provide feedback messages, facilitating application developers to optimize expected outputs.
   * @param messageId Message ID for which feedback is being provided. (required)
   * @param messageFeedbackRequest  (optional)
   * @return Call&lt;StopChatMessageGeneration200Response&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("messages/{message_id}/feedbacks")
  Call<StopChatMessageGeneration200Response> postChatMessageFeedback_0(
    @Path("message_id") String messageId, @Body MessageFeedbackRequest messageFeedbackRequest
  );

}
