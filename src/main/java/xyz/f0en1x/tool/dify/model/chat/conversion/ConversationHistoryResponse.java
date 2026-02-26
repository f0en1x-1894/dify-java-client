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
 * ConversationHistoryResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ConversationHistoryResponse implements Serializable {

  private static final long serialVersionUID = 5049385081251223887L;

  public static final String SERIALIZED_NAME_LIMIT = "limit";
  @JsonProperty(SERIALIZED_NAME_LIMIT)
  @Nullable
  private Integer limit;

  public static final String SERIALIZED_NAME_HAS_MORE = "has_more";
  @JsonProperty(SERIALIZED_NAME_HAS_MORE)
  @Nullable
  private Boolean hasMore;

  public static final String SERIALIZED_NAME_DATA = "data";
  @JsonProperty(SERIALIZED_NAME_DATA)
  @Nullable
  private List<ConversationMessageItem> data = new ArrayList<>();

  public ConversationHistoryResponse addDataItem(ConversationMessageItem dataItem) {
    if (this.data == null) {
      this.data = new ArrayList<>();
    }
    this.data.add(dataItem);
    return this;
  }

}

