package xyz.f0en1x.tool.dify.model.chat.tts;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.File;
import java.io.Serializable;

/**
 * AudioToTextRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class AudioToTextRequest implements Serializable {

  private static final long serialVersionUID = -3639758943118209903L;

  public static final String SERIALIZED_NAME_FILE = "file";
  /**
   * Audio file. Supported: mp3, mp4, mpeg, mpga, m4a, wav, webm. Limit: 15MB.
   */
  @JsonProperty(SERIALIZED_NAME_FILE)
  @Nonnull
  private File _file;

  public static final String SERIALIZED_NAME_USER = "user";
  /**
   * User identifier.
   */
  @JsonProperty(SERIALIZED_NAME_USER)
  @Nonnull
  private String user;

}

