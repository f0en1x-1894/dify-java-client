package xyz.f0en1x.tool.dify.model.chat.chat;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ChatRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChatRequest implements Serializable {

  private static final long serialVersionUID = -1891715969957578330L;

  public static final String SERIALIZED_NAME_QUERY = "query";
  /**
   * User Input/Question content.
   */
  @JsonProperty(SERIALIZED_NAME_QUERY)
  @Nonnull
  private String query;

  public static final String SERIALIZED_NAME_INPUTS = "inputs";
  /**
   * Allows the entry of various variable values defined by the App. Contains key/value pairs. Default {}.
   */
  @JsonProperty(SERIALIZED_NAME_INPUTS)
  @Nullable
  private Map<String, Object> inputs = new HashMap<>();

  /**
   * Mode of response return. &#x60;streaming&#x60; (recommended) uses SSE. &#x60;blocking&#x60; returns after completion (may be interrupted for long processes; not supported in Agent Assistant mode). Cloudflare timeout is 100s.
   */
  @Getter
  @AllArgsConstructor
  public enum ResponseModeEnum {
    STREAMING("streaming"),
    BLOCKING("blocking");

    @JsonValue
    private final String value;

    @JsonCreator
    public static ResponseModeEnum fromValue(String value) {
      for (ResponseModeEnum b : ResponseModeEnum.values()) {
        if (b.value.equalsIgnoreCase(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

  }

  public static final String SERIALIZED_NAME_RESPONSE_MODE = "response_mode";
  /**
   * Mode of response return. &#x60;streaming&#x60; (recommended) uses SSE. &#x60;blocking&#x60; returns after completion (may be interrupted for long processes; not supported in Agent Assistant mode). Cloudflare timeout is 100s.
   */
  @JsonProperty(SERIALIZED_NAME_RESPONSE_MODE)
  @Nullable
  private ResponseModeEnum responseMode = ResponseModeEnum.STREAMING;

  public static final String SERIALIZED_NAME_USER = "user";
  /**
   * User identifier, unique within the application. **Note**: The Service API does not share conversations created by the WebApp. Conversations created through the API are isolated from those created in the WebApp interface.
   */
  @JsonProperty(SERIALIZED_NAME_USER)
  @Nonnull
  private String user;

  public static final String SERIALIZED_NAME_CONVERSATION_ID = "conversation_id";
  /**
   * Conversation ID to continue a conversation. Pass the previous message&#39;s conversation_id.
   */
  @JsonProperty(SERIALIZED_NAME_CONVERSATION_ID)
  @Nullable
  private String conversationId;

  public static final String SERIALIZED_NAME_FILES = "files";
  /**
   * File list (images) for Vision-capable models.
   */
  @JsonProperty(SERIALIZED_NAME_FILES)
  @Nullable
  private List<InputFileObject> files = new ArrayList<>();

  public static final String SERIALIZED_NAME_AUTO_GENERATE_NAME = "auto_generate_name";
  /**
   * Auto-generate conversation title. Default &#x60;true&#x60;. If &#x60;false&#x60;, use conversation rename API with &#x60;auto_generate: true&#x60; for async title generation.
   */
  @JsonProperty(SERIALIZED_NAME_AUTO_GENERATE_NAME)
  @Nullable
  private Boolean autoGenerateName = true;

  public ChatRequest putInputsItem(String key, Object inputsItem) {
    if (this.inputs == null) {
      this.inputs = new HashMap<>();
    }
    this.inputs.put(key, inputsItem);
    return this;
  }

  public ChatRequest addFilesItem(InputFileObject filesItem) {
    if (this.files == null) {
      this.files = new ArrayList<>();
    }
    this.files.add(filesItem);
    return this;
  }

}

