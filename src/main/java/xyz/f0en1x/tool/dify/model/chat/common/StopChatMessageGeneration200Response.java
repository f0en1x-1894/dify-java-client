package xyz.f0en1x.tool.dify.model.chat.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * StopChatMessageGeneration200Response
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class StopChatMessageGeneration200Response implements Serializable {

  private static final long serialVersionUID = 2865118293786294143L;

  public static final String SERIALIZED_NAME_RESULT = "result";
  @JsonProperty(SERIALIZED_NAME_RESULT)
  @Nullable
  private String result;

}

