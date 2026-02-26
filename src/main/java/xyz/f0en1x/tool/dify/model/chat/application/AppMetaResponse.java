package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * AppMetaResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class AppMetaResponse implements Serializable {

  private static final long serialVersionUID = -6899349124090273794L;

  public static final String SERIALIZED_NAME_TOOL_ICONS = "tool_icons";
  /**
   * Tool icons. Keys are tool names.
   */
  @JsonProperty(SERIALIZED_NAME_TOOL_ICONS)
  @Nullable
  private Map<String, AppMetaResponseToolIconsValue> toolIcons = new HashMap<>();

  public AppMetaResponse putToolIconsItem(String key, AppMetaResponseToolIconsValue toolIconsItem) {
    if (this.toolIcons == null) {
      this.toolIcons = new HashMap<>();
    }
    this.toolIcons.put(key, toolIconsItem);
    return this;
  }

}

