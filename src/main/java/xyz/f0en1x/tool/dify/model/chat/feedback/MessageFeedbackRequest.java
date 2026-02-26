package xyz.f0en1x.tool.dify.model.chat.feedback;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * MessageFeedbackRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class MessageFeedbackRequest implements Serializable {

  private static final long serialVersionUID = 1181691459873521509L;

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

  public static final String SERIALIZED_NAME_USER = "user";
  @JsonProperty(SERIALIZED_NAME_USER)
  @Nonnull
  private String user;

  public static final String SERIALIZED_NAME_CONTENT = "content";
  @JsonProperty(SERIALIZED_NAME_CONTENT)
  @Nullable
  private String content;

}

