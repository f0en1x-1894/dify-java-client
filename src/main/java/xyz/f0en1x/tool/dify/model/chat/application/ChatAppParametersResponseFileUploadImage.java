package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * ChatAppParametersResponseFileUploadImage
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ChatAppParametersResponseFileUploadImage implements Serializable {

  private static final long serialVersionUID = 5294126277443301494L;

  public static final String SERIALIZED_NAME_ENABLED = "enabled";
  @JsonProperty(SERIALIZED_NAME_ENABLED)
  @Nullable
  private Boolean enabled;

  public static final String SERIALIZED_NAME_NUMBER_LIMITS = "number_limits";
  @JsonProperty(SERIALIZED_NAME_NUMBER_LIMITS)
  @Nullable
  private Integer numberLimits;

  public static final String SERIALIZED_NAME_DETAIL = "detail";
  @JsonProperty(SERIALIZED_NAME_DETAIL)
  @Nullable
  private String detail;

  /**
   * Gets or Sets transferMethods
   */
  @Getter
  @AllArgsConstructor
  public enum TransferMethodsEnum {
    REMOTE_URL("remote_url"),
    LOCAL_FILE("local_file");

    @JsonValue
    private final String value;

    @JsonCreator
    public static TransferMethodsEnum fromValue(String value) {
      for (TransferMethodsEnum b : TransferMethodsEnum.values()) {
        if (b.value.equalsIgnoreCase(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

  }

  public static final String SERIALIZED_NAME_TRANSFER_METHODS = "transfer_methods";
  @JsonProperty(SERIALIZED_NAME_TRANSFER_METHODS)
  @Nullable
  private List<TransferMethodsEnum> transferMethods = new ArrayList<>();

}

