package xyz.f0en1x.tool.dify.model.chat.annotation;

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
 * AnnotationListResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class AnnotationListResponse implements Serializable {

  private static final long serialVersionUID = 8408226115062773872L;

  public static final String SERIALIZED_NAME_DATA = "data";
  @JsonProperty(SERIALIZED_NAME_DATA)
  @Nullable
  private List<AnnotationItem> data = new ArrayList<>();

  public static final String SERIALIZED_NAME_HAS_MORE = "has_more";
  @JsonProperty(SERIALIZED_NAME_HAS_MORE)
  @Nullable
  private Boolean hasMore;

  public static final String SERIALIZED_NAME_LIMIT = "limit";
  @JsonProperty(SERIALIZED_NAME_LIMIT)
  @Nullable
  private Integer limit;

  public static final String SERIALIZED_NAME_TOTAL = "total";
  @JsonProperty(SERIALIZED_NAME_TOTAL)
  @Nullable
  private Integer total;

  public static final String SERIALIZED_NAME_PAGE = "page";
  @JsonProperty(SERIALIZED_NAME_PAGE)
  @Nullable
  private Integer page;

}

