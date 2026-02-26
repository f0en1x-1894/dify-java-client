package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * ChatAppParametersResponseSystemParameters
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChatAppParametersResponseSystemParameters implements Serializable {

  private static final long serialVersionUID = 6825866740599047617L;

  public static final String SERIALIZED_NAME_FILE_SIZE_LIMIT = "file_size_limit";
  @JsonProperty(SERIALIZED_NAME_FILE_SIZE_LIMIT)
  @Nullable
  private Integer fileSizeLimit;

  public static final String SERIALIZED_NAME_IMAGE_FILE_SIZE_LIMIT = "image_file_size_limit";
  @JsonProperty(SERIALIZED_NAME_IMAGE_FILE_SIZE_LIMIT)
  @Nullable
  private Integer imageFileSizeLimit;

  public static final String SERIALIZED_NAME_AUDIO_FILE_SIZE_LIMIT = "audio_file_size_limit";
  @JsonProperty(SERIALIZED_NAME_AUDIO_FILE_SIZE_LIMIT)
  @Nullable
  private Integer audioFileSizeLimit;

  public static final String SERIALIZED_NAME_VIDEO_FILE_SIZE_LIMIT = "video_file_size_limit";
  @JsonProperty(SERIALIZED_NAME_VIDEO_FILE_SIZE_LIMIT)
  @Nullable
  private Integer videoFileSizeLimit;

}

