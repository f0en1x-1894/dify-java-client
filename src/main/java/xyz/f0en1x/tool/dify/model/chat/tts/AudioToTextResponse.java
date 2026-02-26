package xyz.f0en1x.tool.dify.model.chat.tts;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * AudioToTextResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class AudioToTextResponse implements Serializable {

  private static final long serialVersionUID = 715576849342679116L;

  public static final String SERIALIZED_NAME_TEXT = "text";
  /**
   * Output text from speech recognition.
   */
  @JsonProperty(SERIALIZED_NAME_TEXT)
  @Nullable
  private String text;

}

