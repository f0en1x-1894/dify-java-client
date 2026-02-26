package xyz.f0en1x.tool.dify.model.chat.chat;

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
 * SuggestedQuestionsResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class SuggestedQuestionsResponse implements Serializable {

  private static final long serialVersionUID = -8115681469444557808L;

  public static final String SERIALIZED_NAME_RESULT = "result";
  @JsonProperty(SERIALIZED_NAME_RESULT)
  @Nullable
  private String result;

  public static final String SERIALIZED_NAME_DATA = "data";
  @JsonProperty(SERIALIZED_NAME_DATA)
  @Nullable
  private List<String> data = new ArrayList<>();

  public SuggestedQuestionsResponse addDataItem(String dataItem) {
    if (this.data == null) {
      this.data = new ArrayList<>();
    }
    this.data.add(dataItem);
    return this;
  }

}

