package xyz.f0en1x.tool.dify.model.chat.conversion;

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

/**
 * MessageFileItem
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class MessageFileItem implements Serializable {

  private static final long serialVersionUID = 531504896517484174L;

  public static final String SERIALIZED_NAME_ID = "id";
  @JsonProperty(SERIALIZED_NAME_ID)
  @Nullable
  private String id;

  public static final String SERIALIZED_NAME_TYPE = "type";
  /**
   * File type, e.g., &#39;image&#39;.
   */
  @JsonProperty(SERIALIZED_NAME_TYPE)
  @Nullable
  private String type;

  public static final String SERIALIZED_NAME_URL = "url";
  /**
   * Preview image URL.
   */
  @JsonProperty(SERIALIZED_NAME_URL)
  @Nullable
  private String url;

  /**
   * Who this file belongs to.
   */
  @Getter
  @AllArgsConstructor
  public enum BelongsToEnum {
    USER("user"),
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
   * Who this file belongs to.
   */
  @JsonProperty(SERIALIZED_NAME_BELONGS_TO)
  @Nullable
  private BelongsToEnum belongsTo;

}

