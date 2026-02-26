package xyz.f0en1x.tool.dify.model.chat.conversion;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import xyz.f0en1x.tool.dify.model.chat.common.RetrieverResource;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ConversationMessageItem
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ConversationMessageItem implements Serializable {

  private static final long serialVersionUID = 2651678116308058393L;

  public static final String SERIALIZED_NAME_ID = "id";
  @JsonProperty(SERIALIZED_NAME_ID)
  @Nullable
  private String id;

  public static final String SERIALIZED_NAME_CONVERSATION_ID = "conversation_id";
  @JsonProperty(SERIALIZED_NAME_CONVERSATION_ID)
  @Nullable
  private String conversationId;

  public static final String SERIALIZED_NAME_INPUTS = "inputs";
  @JsonProperty(SERIALIZED_NAME_INPUTS)
  @Nullable
  private Map<String, Object> inputs = new HashMap<>();

  public static final String SERIALIZED_NAME_QUERY = "query";
  @JsonProperty(SERIALIZED_NAME_QUERY)
  @Nullable
  private String query;

  public static final String SERIALIZED_NAME_ANSWER = "answer";
  @JsonProperty(SERIALIZED_NAME_ANSWER)
  @Nullable
  private String answer;

  public static final String SERIALIZED_NAME_MESSAGE_FILES = "message_files";
  @JsonProperty(SERIALIZED_NAME_MESSAGE_FILES)
  @Nullable
  private List<MessageFileItem> messageFiles = new ArrayList<>();

  public static final String SERIALIZED_NAME_FEEDBACK = "feedback";
  @JsonProperty(SERIALIZED_NAME_FEEDBACK)
  @Nullable
  private ConversationMessageItemFeedback feedback;

  public static final String SERIALIZED_NAME_RETRIEVER_RESOURCES = "retriever_resources";
  @JsonProperty(SERIALIZED_NAME_RETRIEVER_RESOURCES)
  @Nullable
  private List<RetrieverResource> retrieverResources = new ArrayList<>();

  public static final String SERIALIZED_NAME_AGENT_THOUGHTS = "agent_thoughts";
  @JsonProperty(SERIALIZED_NAME_AGENT_THOUGHTS)
  @Nullable
  private List<AgentThoughtItem> agentThoughts = new ArrayList<>();

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  @JsonProperty(SERIALIZED_NAME_CREATED_AT)
  @Nullable
  private Long createdAt;

  public ConversationMessageItem putInputsItem(String key, Object inputsItem) {
    if (this.inputs == null) {
      this.inputs = new HashMap<>();
    }
    this.inputs.put(key, inputsItem);
    return this;
  }

  public ConversationMessageItem addMessageFilesItem(MessageFileItem messageFilesItem) {
    if (this.messageFiles == null) {
      this.messageFiles = new ArrayList<>();
    }
    this.messageFiles.add(messageFilesItem);
    return this;
  }

  public ConversationMessageItem addAgentThoughtsItem(AgentThoughtItem agentThoughtsItem) {
    if (this.agentThoughts == null) {
      this.agentThoughts = new ArrayList<>();
    }
    this.agentThoughts.add(agentThoughtsItem);
    return this;
  }

}

