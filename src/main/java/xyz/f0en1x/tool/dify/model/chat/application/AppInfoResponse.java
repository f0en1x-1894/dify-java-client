package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * AppInfoResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class AppInfoResponse implements Serializable {

  private static final long serialVersionUID = -3015861692847674251L;

  public static final String SERIALIZED_NAME_NAME = "name";
  @JsonProperty(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

  public static final String SERIALIZED_NAME_DESCRIPTION = "description";
  @JsonProperty(SERIALIZED_NAME_DESCRIPTION)
  @Nullable
  private String description;

  public static final String SERIALIZED_NAME_TAGS = "tags";
  @JsonProperty(SERIALIZED_NAME_TAGS)
  @Nullable
  private List<String> tags = new ArrayList<>();

}

