package xyz.f0en1x.tool.dify.model.chat.application;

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
 * ChatAppParametersResponseTextToSpeech
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChatAppParametersResponseTextToSpeech implements Serializable {

  private static final long serialVersionUID = 5061580830789012555L;

  public static final String SERIALIZED_NAME_ENABLED = "enabled";
  @JsonProperty(SERIALIZED_NAME_ENABLED)
  @Nullable
  private Boolean enabled;

  public static final String SERIALIZED_NAME_VOICE = "voice";
  @JsonProperty(SERIALIZED_NAME_VOICE)
  @Nullable
  private String voice;

  public static final String SERIALIZED_NAME_LANGUAGE = "language";
  @JsonProperty(SERIALIZED_NAME_LANGUAGE)
  @Nullable
  private String language;

  /**
   * Gets or Sets autoPlay
   */
  @Getter
  @AllArgsConstructor
  public enum AutoPlayEnum {
    ENABLED("enabled"),
    DISABLED("disabled");

    @JsonValue
    private final String value;

    @JsonCreator
    public static AutoPlayEnum fromValue(String value) {
      for (AutoPlayEnum b : AutoPlayEnum.values()) {
        if (b.value.equalsIgnoreCase(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

  }

  public static final String SERIALIZED_NAME_AUTO_PLAY = "autoPlay";
  @JsonProperty(SERIALIZED_NAME_AUTO_PLAY)
  @Nullable
  private AutoPlayEnum autoPlay;

}

