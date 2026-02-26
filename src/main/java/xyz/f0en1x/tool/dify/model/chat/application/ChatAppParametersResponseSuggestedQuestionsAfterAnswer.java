package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * ChatAppParametersResponseSuggestedQuestionsAfterAnswer
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChatAppParametersResponseSuggestedQuestionsAfterAnswer implements Serializable {

  private static final long serialVersionUID = 721310414059797036L;

  public static final String SERIALIZED_NAME_ENABLED = "enabled";
  @JsonProperty(SERIALIZED_NAME_ENABLED)
  @Nullable
  private Boolean enabled;

}

