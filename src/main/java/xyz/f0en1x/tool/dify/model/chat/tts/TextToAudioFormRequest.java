package xyz.f0en1x.tool.dify.model.chat.tts;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * Requires &#x60;user&#x60;. Provide either &#x60;message_id&#x60; or &#x60;text&#x60;.
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class TextToAudioFormRequest implements Serializable {

  private static final long serialVersionUID = 5419412722966187238L;

  public static final String SERIALIZED_NAME_MESSAGE_ID = "message_id";
  /**
   * Message ID (priority if both text and message_id provided).
   */
  @JsonProperty(SERIALIZED_NAME_MESSAGE_ID)
  @Nullable
  private String messageId;

  public static final String SERIALIZED_NAME_TEXT = "text";
  /**
   * Speech content.
   */
  @JsonProperty(SERIALIZED_NAME_TEXT)
  @Nullable
  private String text;

  public static final String SERIALIZED_NAME_USER = "user";
  /**
   * User identifier.
   */
  @JsonProperty(SERIALIZED_NAME_USER)
  @Nonnull
  private String user;

}

