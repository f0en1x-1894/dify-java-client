package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * ChatAppParametersResponseFileUpload
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChatAppParametersResponseFileUpload implements Serializable {

  private static final long serialVersionUID = 6891889515600545843L;

  public static final String SERIALIZED_NAME_IMAGE = "image";
  @JsonProperty(SERIALIZED_NAME_IMAGE)
  @Nullable
  private ChatAppParametersResponseFileUploadImage image;

}

