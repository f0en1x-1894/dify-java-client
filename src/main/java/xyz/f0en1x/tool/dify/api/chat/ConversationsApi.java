package xyz.f0en1x.tool.dify.api.chat;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import xyz.f0en1x.tool.dify.model.chat.conversion.ConversationHistoryResponse;
import xyz.f0en1x.tool.dify.model.chat.conversion.ConversationListItem;
import xyz.f0en1x.tool.dify.model.chat.conversion.ConversationRenameRequest;
import xyz.f0en1x.tool.dify.model.chat.conversion.ConversationVariablesResponse;
import xyz.f0en1x.tool.dify.model.chat.conversion.ConversationsListResponse;
import xyz.f0en1x.tool.dify.model.chat.conversion.DeleteConversationRequest;

public interface ConversationsApi {
  /**
   * Delete Conversation
   * Delete a conversation.
   * @param conversationId Conversation ID. (required)
   * @param deleteConversationRequest  (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @DELETE("conversations/{conversation_id}")
  Call<Void> deleteConversation(
    @Path("conversation_id") String conversationId, @Body DeleteConversationRequest deleteConversationRequest
  );

  /**
   * Delete Conversation
   * Delete a conversation.
   * @param conversationId Conversation ID. (required)
   * @param deleteConversationRequest  (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @DELETE("conversations/{conversation_id}")
  Call<Void> deleteConversation_0(
    @Path("conversation_id") String conversationId, @Body DeleteConversationRequest deleteConversationRequest
  );

  /**
   * Get Conversation History Messages
   * Returns historical chat records in a scrolling load format, with the first page returning the latest &#x60;{limit}&#x60; messages, i.e., in reverse order.
   * @param conversationId Conversation ID. (required)
   * @param user User identifier. **Note**: The Service API does not share conversations created by the WebApp. Conversations created through the API are isolated from those created in the WebApp interface. (required)
   * @param firstId The ID of the first chat record on the current page, default is null (for fetching the latest). For subsequent pages, use the ID of the first message from the current list to get older messages. (optional)
   * @param limit How many chat history messages to return in one request, default is 20. (optional, default to 20)
   * @return Call&lt;ConversationHistoryResponse&gt;
   */
  @GET("messages")
  Call<ConversationHistoryResponse> getConversationHistory(
    @Query("conversation_id") String conversationId, @Query("user") String user, @Query("first_id") String firstId, @Query("limit") Integer limit
  );

  /**
   * Get Conversation History Messages
   * Returns historical chat records in a scrolling load format, with the first page returning the latest &#x60;{limit}&#x60; messages, i.e., in reverse order.
   * @param conversationId Conversation ID. (required)
   * @param user User identifier. **Note**: The Service API does not share conversations created by the WebApp. Conversations created through the API are isolated from those created in the WebApp interface. (required)
   * @param firstId The ID of the first chat record on the current page, default is null (for fetching the latest). For subsequent pages, use the ID of the first message from the current list to get older messages. (optional)
   * @param limit How many chat history messages to return in one request, default is 20. (optional, default to 20)
   * @return Call&lt;ConversationHistoryResponse&gt;
   */
  @GET("messages")
  Call<ConversationHistoryResponse> getConversationHistory_0(
    @Query("conversation_id") String conversationId, @Query("user") String user, @Query("first_id") String firstId, @Query("limit") Integer limit
  );

  /**
   * Get Conversation Variables
   * Retrieve variables from a specific conversation.
   * @param conversationId The ID of the conversation to retrieve variables from. (required)
   * @param user The user identifier. (required)
   * @param lastId (Optional) The ID of the last record on the current page (for pagination). (optional)
   * @param limit (Optional) How many records to return. Default 20, Min 1, Max 100. (optional, default to 20)
   * @param variableName (Optional) Filter variables by a specific name. (optional)
   * @return Call&lt;ConversationVariablesResponse&gt;
   */
  @GET("conversations/{conversation_id}/variables")
  Call<ConversationVariablesResponse> getConversationVariables(
    @Path("conversation_id") String conversationId, @Query("user") String user, @Query("last_id") String lastId, @Query("limit") Integer limit, @Query("variable_name") String variableName
  );

  /**
   * Get Conversation Variables
   * Retrieve variables from a specific conversation.
   * @param conversationId The ID of the conversation to retrieve variables from. (required)
   * @param user The user identifier. (required)
   * @param lastId (Optional) The ID of the last record on the current page (for pagination). (optional)
   * @param limit (Optional) How many records to return. Default 20, Min 1, Max 100. (optional, default to 20)
   * @param variableName (Optional) Filter variables by a specific name. (optional)
   * @return Call&lt;ConversationVariablesResponse&gt;
   */
  @GET("conversations/{conversation_id}/variables")
  Call<ConversationVariablesResponse> getConversationVariables_0(
    @Path("conversation_id") String conversationId, @Query("user") String user, @Query("last_id") String lastId, @Query("limit") Integer limit, @Query("variable_name") String variableName
  );

  /**
   * Get Conversations
   * Retrieve the conversation list for the current user, defaulting to the most recent 20 entries.
   * @param user User identifier. **Note**: The Service API does not share conversations created by the WebApp. Conversations created through the API are isolated from those created in the WebApp interface. (required)
   * @param lastId (Optional) The ID of the last record on the current page (for pagination). (optional)
   * @param limit (Optional) How many records to return. Default 20, Min 1, Max 100. (optional, default to 20)
   * @param sortBy Sorting Field. Default: -updated_at. &#39;-&#39; prefix for descending. (optional, default to -updated_at)
   * @return Call&lt;ConversationsListResponse&gt;
   */
  @GET("conversations")
  Call<ConversationsListResponse> getConversationsList(
    @Query("user") String user, @Query("last_id") String lastId, @Query("limit") Integer limit, @Query("sort_by") String sortBy
  );

  /**
   * Get Conversations
   * Retrieve the conversation list for the current user, defaulting to the most recent 20 entries.
   * @param user User identifier. **Note**: The Service API does not share conversations created by the WebApp. Conversations created through the API are isolated from those created in the WebApp interface. (required)
   * @param lastId (Optional) The ID of the last record on the current page (for pagination). (optional)
   * @param limit (Optional) How many records to return. Default 20, Min 1, Max 100. (optional, default to 20)
   * @param sortBy Sorting Field. Default: -updated_at. &#39;-&#39; prefix for descending. (optional, default to -updated_at)
   * @return Call&lt;ConversationsListResponse&gt;
   */
  @GET("conversations")
  Call<ConversationsListResponse> getConversationsList_0(
    @Query("user") String user, @Query("last_id") String lastId, @Query("limit") Integer limit, @Query("sort_by") String sortBy
  );

  /**
   * Conversation Rename
   * Rename the session. The session name is used for display on clients that support multiple sessions.
   * @param conversationId Conversation ID. (required)
   * @param conversationRenameRequest  (optional)
   * @return Call&lt;ConversationListItem&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("conversations/{conversation_id}/name")
  Call<ConversationListItem> renameConversation(
    @Path("conversation_id") String conversationId, @Body ConversationRenameRequest conversationRenameRequest
  );

  /**
   * Conversation Rename
   * Rename the session. The session name is used for display on clients that support multiple sessions.
   * @param conversationId Conversation ID. (required)
   * @param conversationRenameRequest  (optional)
   * @return Call&lt;ConversationListItem&gt;
   */
  @Headers({
    "Content-Type:application/json"
  })
  @POST("conversations/{conversation_id}/name")
  Call<ConversationListItem> renameConversation_0(
    @Path("conversation_id") String conversationId, @Body ConversationRenameRequest conversationRenameRequest
  );

}
