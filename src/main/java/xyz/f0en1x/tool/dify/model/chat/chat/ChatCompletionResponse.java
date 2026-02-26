package xyz.f0en1x.tool.dify.model.chat.chat;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * Response object for blocking mode chat completion.
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChatCompletionResponse implements Serializable {

  private static final long serialVersionUID = -2557779330763195566L;

  public static final String SERIALIZED_NAME_EVENT = "event";
  /**
   * Event type, fixed as &#x60;message&#x60;.
   */
  @JsonProperty(SERIALIZED_NAME_EVENT)
  @Nullable
  private String event;

  public static final String SERIALIZED_NAME_TASK_ID = "task_id";
  /**
   * Task ID for request tracking and stop response API.
   */
  @JsonProperty(SERIALIZED_NAME_TASK_ID)
  @Nullable
  private String taskId;

  public static final String SERIALIZED_NAME_ID = "id";
  /**
   * Unique ID of this response/message event.
   */
  @JsonProperty(SERIALIZED_NAME_ID)
  @Nullable
  private String id;

  public static final String SERIALIZED_NAME_MESSAGE_ID = "message_id";
  /**
   * Unique message ID.
   */
  @JsonProperty(SERIALIZED_NAME_MESSAGE_ID)
  @Nullable
  private String messageId;

  public static final String SERIALIZED_NAME_CONVERSATION_ID = "conversation_id";
  /**
   * Conversation ID.
   */
  @JsonProperty(SERIALIZED_NAME_CONVERSATION_ID)
  @Nullable
  private String conversationId;

  public static final String SERIALIZED_NAME_MODE = "mode";
  /**
   * App mode, fixed as &#x60;chat&#x60;.
   */
  @JsonProperty(SERIALIZED_NAME_MODE)
  @Nullable
  private String mode;

  public static final String SERIALIZED_NAME_ANSWER = "answer";
  /**
   * Complete response content.
   */
  @JsonProperty(SERIALIZED_NAME_ANSWER)
  @Nullable
  private String answer;

  public static final String SERIALIZED_NAME_METADATA = "metadata";
  /**
   * Get metadata
   */
  @JsonProperty(SERIALIZED_NAME_METADATA)
  @Nullable
  private ChatCompletionResponseMetadata metadata;

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  /**
   * Message creation timestamp (Unix epoch seconds).
   */
  @JsonProperty(SERIALIZED_NAME_CREATED_AT)
  @Nullable
  private Long createdAt;

}

