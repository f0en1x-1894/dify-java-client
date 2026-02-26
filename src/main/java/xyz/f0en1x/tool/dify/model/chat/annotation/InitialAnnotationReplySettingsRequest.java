package xyz.f0en1x.tool.dify.model.chat.annotation;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * InitialAnnotationReplySettingsRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class InitialAnnotationReplySettingsRequest implements Serializable {

  private static final long serialVersionUID = -5887289060571080398L;

  public static final String SERIALIZED_NAME_EMBEDDING_PROVIDER_NAME = "embedding_provider_name";
  /**
   * Specified embedding model provider name (Optional).
   */
  @JsonProperty(SERIALIZED_NAME_EMBEDDING_PROVIDER_NAME)
  @Nullable
  private String embeddingProviderName;

  public static final String SERIALIZED_NAME_EMBEDDING_MODEL_NAME = "embedding_model_name";
  /**
   * Specified embedding model name (Optional).
   */
  @JsonProperty(SERIALIZED_NAME_EMBEDDING_MODEL_NAME)
  @Nullable
  private String embeddingModelName;

  public static final String SERIALIZED_NAME_SCORE_THRESHOLD = "score_threshold";
  /**
   * Similarity threshold for matching annotated replies.
   */
  @JsonProperty(SERIALIZED_NAME_SCORE_THRESHOLD)
  @Nonnull
  private Float scoreThreshold;

}

