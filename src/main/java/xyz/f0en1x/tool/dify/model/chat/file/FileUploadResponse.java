package xyz.f0en1x.tool.dify.model.chat.file;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * FileUploadResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class FileUploadResponse implements Serializable {

  private static final long serialVersionUID = -2196989277982505962L;

  public static final String SERIALIZED_NAME_ID = "id";
  @JsonProperty(SERIALIZED_NAME_ID)
  @Nullable
  private String id;

  public static final String SERIALIZED_NAME_NAME = "name";
  @JsonProperty(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

  public static final String SERIALIZED_NAME_SIZE = "size";
  @JsonProperty(SERIALIZED_NAME_SIZE)
  @Nullable
  private Integer size;

  public static final String SERIALIZED_NAME_EXTENSION = "extension";
  @JsonProperty(SERIALIZED_NAME_EXTENSION)
  @Nullable
  private String extension;

  public static final String SERIALIZED_NAME_MIME_TYPE = "mime_type";
  @JsonProperty(SERIALIZED_NAME_MIME_TYPE)
  @Nullable
  private String mimeType;

  public static final String SERIALIZED_NAME_CREATED_BY = "created_by";
  @JsonProperty(SERIALIZED_NAME_CREATED_BY)
  @Nullable
  private String createdBy;

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  @JsonProperty(SERIALIZED_NAME_CREATED_AT)
  @Nullable
  private Long createdAt;

}

