package xyz.f0en1x.tool.dify.model.chat.stream;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

import javax.annotation.Nonnull;

/**
 * StreamEventChatMessageFile
 */
@AllArgsConstructor
@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = true)
public class StreamEventChatMessageFile extends ChunkChatEvent {

  private static final long serialVersionUID = 7044972912444852010L;

  public static final String SERIALIZED_NAME_ID = "id";
  /**
   * File unique ID.
   */
  @JsonProperty(SERIALIZED_NAME_ID)
  @Nonnull
  private String id;

  /**
   * File type, currently only &#39;image&#39;.
   */
  @Getter
  @AllArgsConstructor
  public enum TypeEnum {
    IMAGE("image");

    @JsonValue
    private final String value;

    @JsonCreator
    public static TypeEnum fromValue(String value) {
      for (TypeEnum b : TypeEnum.values()) {
        if (b.value.equalsIgnoreCase(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

  }

  public static final String SERIALIZED_NAME_TYPE = "type";
  /**
   * File type, currently only &#39;image&#39;.
   */
  @JsonProperty(SERIALIZED_NAME_TYPE)
  @Nonnull
  private TypeEnum type;

  /**
   * Who this file belongs to, always &#39;assistant&#39; here.
   */
  @Getter
  @AllArgsConstructor
  public enum BelongsToEnum {
    ASSISTANT("assistant");

    @JsonValue
    private final String value;

    @JsonCreator
    public static BelongsToEnum fromValue(String value) {
      for (BelongsToEnum b : BelongsToEnum.values()) {
        if (b.value.equalsIgnoreCase(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

  }

  public static final String SERIALIZED_NAME_BELONGS_TO = "belongs_to";
  /**
   * Who this file belongs to, always &#39;assistant&#39; here.
   */
  @JsonProperty(SERIALIZED_NAME_BELONGS_TO)
  @Nonnull
  private BelongsToEnum belongsTo;

  public static final String SERIALIZED_NAME_URL = "url";
  /**
   * Remote URL of the file.
   */
  @JsonProperty(SERIALIZED_NAME_URL)
  @Nonnull
  private String url;

  public static final String SERIALIZED_NAME_CONVERSATION_ID = "conversation_id";
  /**
   * Conversation ID.
   */
  @JsonProperty(SERIALIZED_NAME_CONVERSATION_ID)
  @Nonnull
  private String conversationId;

  public StreamEventChatMessageFile() {
    super(EventEnum.MESSAGE_FILE);
  }

}

