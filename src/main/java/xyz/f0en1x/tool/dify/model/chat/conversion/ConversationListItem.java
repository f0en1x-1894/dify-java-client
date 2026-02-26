package xyz.f0en1x.tool.dify.model.chat.conversion;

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
 * ConversationListItem
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ConversationListItem implements Serializable {

  private static final long serialVersionUID = -5889801433834609922L;

  public static final String SERIALIZED_NAME_ID = "id";
  @JsonProperty(SERIALIZED_NAME_ID)
  @Nullable
  private String id;

  public static final String SERIALIZED_NAME_NAME = "name";
  @JsonProperty(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

  public static final String SERIALIZED_NAME_INPUTS = "inputs";
  @JsonProperty(SERIALIZED_NAME_INPUTS)
  @Nullable
  private Map<String, Object> inputs = new HashMap<>();

  public static final String SERIALIZED_NAME_STATUS = "status";
  @JsonProperty(SERIALIZED_NAME_STATUS)
  @Nullable
  private String status;

  public static final String SERIALIZED_NAME_INTRODUCTION = "introduction";
  @JsonProperty(SERIALIZED_NAME_INTRODUCTION)
  @Nullable
  private String introduction;

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  @JsonProperty(SERIALIZED_NAME_CREATED_AT)
  @Nullable
  private Long createdAt;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updated_at";
  @JsonProperty(SERIALIZED_NAME_UPDATED_AT)
  @Nullable
  private Long updatedAt;

  public ConversationListItem putInputsItem(String key, Object inputsItem) {
    if (this.inputs == null) {
      this.inputs = new HashMap<>();
    }
    this.inputs.put(key, inputsItem);
    return this;
  }

}

