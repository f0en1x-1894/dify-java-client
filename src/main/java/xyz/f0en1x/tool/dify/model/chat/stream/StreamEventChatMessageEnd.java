package xyz.f0en1x.tool.dify.model.chat.stream;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import xyz.f0en1x.tool.dify.model.chat.chat.ChatCompletionResponseMetadata;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/**
 * StreamEventChatMessageEnd
 */
@AllArgsConstructor
@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = true)
public class StreamEventChatMessageEnd extends ChunkChatEvent {

  private static final long serialVersionUID = -2457599585784878774L;

  public static final String SERIALIZED_NAME_TASK_ID = "task_id";
  @JsonProperty(SERIALIZED_NAME_TASK_ID)
  @Nullable
  private String taskId;

  public static final String SERIALIZED_NAME_MESSAGE_ID = "message_id";
  @JsonProperty(SERIALIZED_NAME_MESSAGE_ID)
  @Nullable
  private String messageId;

  public static final String SERIALIZED_NAME_CONVERSATION_ID = "conversation_id";
  @JsonProperty(SERIALIZED_NAME_CONVERSATION_ID)
  @Nullable
  private String conversationId;

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  @JsonProperty(SERIALIZED_NAME_CREATED_AT)
  @Nullable
  private Long createdAt;

  public static final String SERIALIZED_NAME_METADATA = "metadata";
  @JsonProperty(SERIALIZED_NAME_METADATA)
  @Nonnull
  private ChatCompletionResponseMetadata metadata;

  public StreamEventChatMessageEnd() {
    super(EventEnum.MESSAGE_END);
  }

}

