package xyz.f0en1x.tool.dify.model.chat.stream;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/**
 * StreamEventChatTtsMessageEnd
 */
@AllArgsConstructor
@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = true)
public class StreamEventChatTtsMessageEnd extends ChunkChatEvent {

  private static final long serialVersionUID = -6437382419475650013L;

  public static final String SERIALIZED_NAME_TASK_ID = "task_id";
  /**
   * Task ID.
   */
  @JsonProperty(SERIALIZED_NAME_TASK_ID)
  @Nullable
  private String taskId;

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

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  /**
   * Creation timestamp.
   */
  @JsonProperty(SERIALIZED_NAME_CREATED_AT)
  @Nullable
  private Long createdAt;

  public static final String SERIALIZED_NAME_AUDIO = "audio";
  /**
   * Empty string for end event.
   */
  @JsonProperty(SERIALIZED_NAME_AUDIO)
  @Nonnull
  private String audio;

  public StreamEventChatTtsMessageEnd() {
    super(EventEnum.TTS_MESSAGE_END);
  }

}

