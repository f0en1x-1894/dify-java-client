package xyz.f0en1x.tool.dify.model.chat.conversion;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * ConversationVariableItem
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ConversationVariableItem implements Serializable {

  private static final long serialVersionUID = -1357538094277777320L;

  public static final String SERIALIZED_NAME_ID = "id";
  /**
   * Variable ID.
   */
  @JsonProperty(SERIALIZED_NAME_ID)
  @Nullable
  private String id;

  public static final String SERIALIZED_NAME_NAME = "name";
  /**
   * Variable name.
   */
  @JsonProperty(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

  public static final String SERIALIZED_NAME_VALUE_TYPE = "value_type";
  /**
   * Variable type (string, number, object, json, etc.).
   */
  @JsonProperty(SERIALIZED_NAME_VALUE_TYPE)
  @Nullable
  private String valueType;

  public static final String SERIALIZED_NAME_VALUE = "value";
  /**
   * Variable value (can be a JSON string for complex types).
   */
  @JsonProperty(SERIALIZED_NAME_VALUE)
  @Nullable
  private String value;

  public static final String SERIALIZED_NAME_DESCRIPTION = "description";
  /**
   * Variable description.
   */
  @JsonProperty(SERIALIZED_NAME_DESCRIPTION)
  @Nullable
  private String description;

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  /**
   * Creation timestamp.
   */
  @JsonProperty(SERIALIZED_NAME_CREATED_AT)
  @Nullable
  private Long createdAt;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updated_at";
  /**
   * Last update timestamp.
   */
  @JsonProperty(SERIALIZED_NAME_UPDATED_AT)
  @Nullable
  private Long updatedAt;

}

