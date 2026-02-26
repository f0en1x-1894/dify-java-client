package xyz.f0en1x.tool.dify.model.chat.chat;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import xyz.f0en1x.tool.dify.model.chat.common.RetrieverResource;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/**
 * ChatCompletionResponseMetadata
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChatCompletionResponseMetadata {
  public static final String SERIALIZED_NAME_USAGE = "usage";
  @JsonProperty(SERIALIZED_NAME_USAGE)
  @Nullable
  private Usage usage;

  public static final String SERIALIZED_NAME_RETRIEVER_RESOURCES = "retriever_resources";
  @JsonProperty(SERIALIZED_NAME_RETRIEVER_RESOURCES)
  @Nullable
  private List<RetrieverResource> retrieverResources = new ArrayList<>();

  public ChatCompletionResponseMetadata addRetrieverResourcesItem(RetrieverResource retrieverResourcesItem) {
    if (this.retrieverResources == null) {
      this.retrieverResources = new ArrayList<>();
    }
    this.retrieverResources.add(retrieverResourcesItem);
    return this;
  }

}

