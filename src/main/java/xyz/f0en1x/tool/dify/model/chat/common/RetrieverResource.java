package xyz.f0en1x.tool.dify.model.chat.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * Citation and Attribution information for a resource.
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class RetrieverResource implements Serializable {

  private static final long serialVersionUID = 1441695959471071647L;

  public static final String SERIALIZED_NAME_POSITION = "position";
  @JsonProperty(SERIALIZED_NAME_POSITION)
  @Nullable
  private Integer position;

  public static final String SERIALIZED_NAME_DATASET_ID = "dataset_id";
  @JsonProperty(SERIALIZED_NAME_DATASET_ID)
  @Nullable
  private String datasetId;

  public static final String SERIALIZED_NAME_DATASET_NAME = "dataset_name";
  @JsonProperty(SERIALIZED_NAME_DATASET_NAME)
  @Nullable
  private String datasetName;

  public static final String SERIALIZED_NAME_DOCUMENT_ID = "document_id";
  @JsonProperty(SERIALIZED_NAME_DOCUMENT_ID)
  @Nullable
  private String documentId;

  public static final String SERIALIZED_NAME_DOCUMENT_NAME = "document_name";
  @JsonProperty(SERIALIZED_NAME_DOCUMENT_NAME)
  @Nullable
  private String documentName;

  public static final String SERIALIZED_NAME_SEGMENT_ID = "segment_id";
  @JsonProperty(SERIALIZED_NAME_SEGMENT_ID)
  @Nullable
  private String segmentId;

  public static final String SERIALIZED_NAME_SCORE = "score";
  @JsonProperty(SERIALIZED_NAME_SCORE)
  @Nullable
  private Float score;

  public static final String SERIALIZED_NAME_CONTENT = "content";
  @JsonProperty(SERIALIZED_NAME_CONTENT)
  @Nullable
  private String content;

}

