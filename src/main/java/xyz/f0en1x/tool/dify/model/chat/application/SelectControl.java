package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * SelectControl
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class SelectControl implements Serializable {

  private static final long serialVersionUID = -2956410702048367067L;

  public static final String SERIALIZED_NAME_LABEL = "label";
  @JsonProperty(SERIALIZED_NAME_LABEL)
  @Nonnull
  private String label;

  public static final String SERIALIZED_NAME_VARIABLE = "variable";
  @JsonProperty(SERIALIZED_NAME_VARIABLE)
  @Nonnull
  private String variable;

  public static final String SERIALIZED_NAME_REQUIRED = "required";
  @JsonProperty(SERIALIZED_NAME_REQUIRED)
  @Nonnull
  private Boolean required;

  public static final String SERIALIZED_NAME_DEFAULT = "default";
  @JsonProperty(SERIALIZED_NAME_DEFAULT)
  @Nullable
  private String _default;

  public static final String SERIALIZED_NAME_OPTIONS = "options";
  @JsonProperty(SERIALIZED_NAME_OPTIONS)
  @Nonnull
  private List<String> options = new ArrayList<>();

  public SelectControl addOptionsItem(String optionsItem) {
    this.options.add(optionsItem);
    return this;
  }

}

