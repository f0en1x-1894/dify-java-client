package xyz.f0en1x.tool.dify.model.chat.chat;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Model usage information.
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class Usage implements Serializable {

  private static final long serialVersionUID = -8138383362269769018L;

  public static final String SERIALIZED_NAME_PROMPT_TOKENS = "prompt_tokens";
  @JsonProperty(SERIALIZED_NAME_PROMPT_TOKENS)
  @Nullable
  private Integer promptTokens;

  public static final String SERIALIZED_NAME_PROMPT_UNIT_PRICE = "prompt_unit_price";
  @JsonProperty(SERIALIZED_NAME_PROMPT_UNIT_PRICE)
  @Nullable
  private BigDecimal promptUnitPrice;

  public static final String SERIALIZED_NAME_PROMPT_PRICE_UNIT = "prompt_price_unit";
  @JsonProperty(SERIALIZED_NAME_PROMPT_PRICE_UNIT)
  @Nullable
  private BigDecimal promptPriceUnit;

  public static final String SERIALIZED_NAME_PROMPT_PRICE = "prompt_price";
  @JsonProperty(SERIALIZED_NAME_PROMPT_PRICE)
  @Nullable
  private BigDecimal promptPrice;

  public static final String SERIALIZED_NAME_COMPLETION_TOKENS = "completion_tokens";
  @JsonProperty(SERIALIZED_NAME_COMPLETION_TOKENS)
  @Nullable
  private Integer completionTokens;

  public static final String SERIALIZED_NAME_COMPLETION_UNIT_PRICE = "completion_unit_price";
  @JsonProperty(SERIALIZED_NAME_COMPLETION_UNIT_PRICE)
  @Nullable
  private BigDecimal completionUnitPrice;

  public static final String SERIALIZED_NAME_COMPLETION_PRICE_UNIT = "completion_price_unit";
  @JsonProperty(SERIALIZED_NAME_COMPLETION_PRICE_UNIT)
  @Nullable
  private BigDecimal completionPriceUnit;

  public static final String SERIALIZED_NAME_COMPLETION_PRICE = "completion_price";
  @JsonProperty(SERIALIZED_NAME_COMPLETION_PRICE)
  @Nullable
  private BigDecimal completionPrice;

  public static final String SERIALIZED_NAME_TOTAL_TOKENS = "total_tokens";
  @JsonProperty(SERIALIZED_NAME_TOTAL_TOKENS)
  @Nullable
  private Integer totalTokens;

  public static final String SERIALIZED_NAME_TOTAL_PRICE = "total_price";
  @JsonProperty(SERIALIZED_NAME_TOTAL_PRICE)
  @Nullable
  private BigDecimal totalPrice;

  public static final String SERIALIZED_NAME_CURRENCY = "currency";
  @JsonProperty(SERIALIZED_NAME_CURRENCY)
  @Nullable
  private String currency;

  public static final String SERIALIZED_NAME_LATENCY = "latency";
  @JsonProperty(SERIALIZED_NAME_LATENCY)
  @Nullable
  private Double latency;

}

