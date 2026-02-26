package xyz.f0en1x.tool.dify.model.chat.conversion;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * AgentThoughtItem
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class AgentThoughtItem implements Serializable {

  private static final long serialVersionUID = 9003660280205485612L;

  public static final String SERIALIZED_NAME_ID = "id";
  /**
   * Agent thought ID.
   */
  @JsonProperty(SERIALIZED_NAME_ID)
  @Nullable
  private String id;

  public static final String SERIALIZED_NAME_MESSAGE_ID = "message_id";
  /**
   * Unique message ID this thought belongs to.
   */
  @JsonProperty(SERIALIZED_NAME_MESSAGE_ID)
  @Nullable
  private String messageId;

  public static final String SERIALIZED_NAME_POSITION = "position";
  /**
   * Position of this thought.
   */
  @JsonProperty(SERIALIZED_NAME_POSITION)
  @Nullable
  private Integer position;

  public static final String SERIALIZED_NAME_THOUGHT = "thought";
  /**
   * What LLM is thinking.
   */
  @JsonProperty(SERIALIZED_NAME_THOUGHT)
  @Nullable
  private String thought;

  public static final String SERIALIZED_NAME_TOOL = "tool";
  /**
   * Tools called, split by &#39;;&#39;.
   */
  @JsonProperty(SERIALIZED_NAME_TOOL)
  @Nullable
  private String tool;

  public static final String SERIALIZED_NAME_TOOL_INPUT = "tool_input";
  /**
   * Input of tools in JSON format.
   */
  @JsonProperty(SERIALIZED_NAME_TOOL_INPUT)
  @Nullable
  private String toolInput;

  public static final String SERIALIZED_NAME_OBSERVATION = "observation";
  /**
   * Response from tool calls.
   */
  @JsonProperty(SERIALIZED_NAME_OBSERVATION)
  @Nullable
  private String observation;

  public static final String SERIALIZED_NAME_FILES = "files";
  /**
   * File IDs related to this thought (from example, Markdown text says &#39;message_files&#39;).
   */
  @JsonProperty(SERIALIZED_NAME_FILES)
  @Nullable
  private List<String> files = new ArrayList<>();

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  /**
   * Creation timestamp.
   */
  @JsonProperty(SERIALIZED_NAME_CREATED_AT)
  @Nullable
  private Long createdAt;

  public AgentThoughtItem addFilesItem(String filesItem) {
    if (this.files == null) {
      this.files = new LinkedList<>();
    }
    this.files.add(filesItem);
    return this;
  }

}

