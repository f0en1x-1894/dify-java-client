package xyz.f0en1x.tool.dify.model.chat.feedback;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * FeedbackItem
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class FeedbackItem implements Serializable {

  private static final long serialVersionUID = -2420657541731609435L;

  public static final String SERIALIZED_NAME_ID = "id";
  @JsonProperty(SERIALIZED_NAME_ID)
  @Nullable
  private String id;

  public static final String SERIALIZED_NAME_APP_ID = "app_id";
  @JsonProperty(SERIALIZED_NAME_APP_ID)
  @Nullable
  private String appId;

  public static final String SERIALIZED_NAME_CONVERSATION_ID = "conversation_id";
  @JsonProperty(SERIALIZED_NAME_CONVERSATION_ID)
  @Nullable
  private String conversationId;

  public static final String SERIALIZED_NAME_MESSAGE_ID = "message_id";
  @JsonProperty(SERIALIZED_NAME_MESSAGE_ID)
  @Nullable
  private String messageId;

  /**
   * Gets or Sets rating
   */
  @Getter
  @AllArgsConstructor
  public enum RatingEnum {
    LIKE("like"),
    DISLIKE("dislike");

    @JsonValue
    private final String value;

    @JsonCreator
    public static RatingEnum fromValue(String value) {
      for (RatingEnum b : RatingEnum.values()) {
        if (b.value.equalsIgnoreCase(value)) {
          return b;
        }
      }
      return null;
    }

  }

  public static final String SERIALIZED_NAME_RATING = "rating";
  @JsonProperty(SERIALIZED_NAME_RATING)
  @Nullable
  private RatingEnum rating;

  public static final String SERIALIZED_NAME_CONTENT = "content";
  @JsonProperty(SERIALIZED_NAME_CONTENT)
  @Nullable
  private String content;

  public static final String SERIALIZED_NAME_FROM_SOURCE = "from_source";
  @JsonProperty(SERIALIZED_NAME_FROM_SOURCE)
  @Nullable
  private String fromSource;

  public static final String SERIALIZED_NAME_FROM_END_USER_ID = "from_end_user_id";
  @JsonProperty(SERIALIZED_NAME_FROM_END_USER_ID)
  @Nullable
  private String fromEndUserId;

  public static final String SERIALIZED_NAME_FROM_ACCOUNT_ID = "from_account_id";
  @JsonProperty(SERIALIZED_NAME_FROM_ACCOUNT_ID)
  @Nullable
  private String fromAccountId;

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  @JsonProperty(SERIALIZED_NAME_CREATED_AT)
  @Nullable
  private OffsetDateTime createdAt;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updated_at";
  @JsonProperty(SERIALIZED_NAME_UPDATED_AT)
  @Nullable
  private OffsetDateTime updatedAt;

}

