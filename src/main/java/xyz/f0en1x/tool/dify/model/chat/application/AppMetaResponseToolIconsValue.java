package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * AppMetaResponseToolIconsValue
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class AppMetaResponseToolIconsValue implements Serializable {

  private static final long serialVersionUID = 6290816830208824676L;

  public static final String SERIALIZED_NAME_BACKGROUND = "background";
  /**
   * Background color in hex format.
   */
  @JsonProperty(SERIALIZED_NAME_BACKGROUND)
  @Nullable
  private String background;

  public static final String SERIALIZED_NAME_CONTENT = "content";
  /**
   * Emoji content.
   */
  @JsonProperty(SERIALIZED_NAME_CONTENT)
  @Nullable
  private String content;

}

