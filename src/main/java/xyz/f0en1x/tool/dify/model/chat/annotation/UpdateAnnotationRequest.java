package xyz.f0en1x.tool.dify.model.chat.annotation;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;

/**
 * UpdateAnnotationRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class UpdateAnnotationRequest implements Serializable {

  private static final long serialVersionUID = -5432416478135922862L;

  public static final String SERIALIZED_NAME_QUESTION = "question";
  @JsonProperty(SERIALIZED_NAME_QUESTION)
  @Nonnull
  private String question;

  public static final String SERIALIZED_NAME_ANSWER = "answer";
  @JsonProperty(SERIALIZED_NAME_ANSWER)
  @Nonnull
  private String answer;

}

