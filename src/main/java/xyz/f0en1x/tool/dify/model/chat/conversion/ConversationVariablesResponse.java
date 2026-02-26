package xyz.f0en1x.tool.dify.model.chat.conversion;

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
 * ConversationVariablesResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ConversationVariablesResponse implements Serializable {

  private static final long serialVersionUID = -3245793390859328381L;

  public static final String SERIALIZED_NAME_LIMIT = "limit";
  /**
   * Number of items per page.
   */
  @JsonProperty(SERIALIZED_NAME_LIMIT)
  @Nullable
  private Integer limit;

  public static final String SERIALIZED_NAME_HAS_MORE = "has_more";
  /**
   * Whether there is a next page.
   */
  @JsonProperty(SERIALIZED_NAME_HAS_MORE)
  @Nullable
  private Boolean hasMore;

  public static final String SERIALIZED_NAME_DATA = "data";
  @JsonProperty(SERIALIZED_NAME_DATA)
  @Nullable
  private List<ConversationVariableItem> data = new ArrayList<>();

  public ConversationVariablesResponse addDataItem(ConversationVariableItem dataItem) {
    if (this.data == null) {
      this.data = new ArrayList<>();
    }
    this.data.add(dataItem);
    return this;
  }

}

