package xyz.f0en1x.tool.dify.model.chat.chat;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * InputFileObject
 */
@AllArgsConstructor
@SuperBuilder
@Data
@NoArgsConstructor
public class InputFileObject implements Serializable {

  private static final long serialVersionUID = 5176677348105756207L;

  /**
   * Supported type: &#x60;image&#x60;.
   */
  @Getter
  @AllArgsConstructor
  public enum TypeEnum {
    IMAGE("image");

    @JsonValue
    private final String value;

    @JsonCreator
    public static TypeEnum fromValue(String value) {
      for (TypeEnum b : TypeEnum.values()) {
        if (b.value.equalsIgnoreCase(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

  }

  public static final String SERIALIZED_NAME_TYPE = "type";
  /**
   * Supported type: &#x60;image&#x60;.
   */
  @JsonProperty(SERIALIZED_NAME_TYPE)
  @Nonnull
  private TypeEnum type;

  /**
   * Transfer method, &#x60;remote_url&#x60; for image URL / &#x60;local_file&#x60; for file upload
   */
  @Getter
  @AllArgsConstructor
  public enum TransferMethodEnum {
    REMOTE_URL("remote_url"),
    LOCAL_FILE("local_file");

    @JsonValue
    private final String value;

    @JsonCreator
    public static TransferMethodEnum fromValue(String value) {
      for (TransferMethodEnum b : TransferMethodEnum.values()) {
        if (b.value.equalsIgnoreCase(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

  }

  public static final String SERIALIZED_NAME_TRANSFER_METHOD = "transfer_method";
  /**
   * Transfer method, &#x60;remote_url&#x60; for image URL / &#x60;local_file&#x60; for file upload
   */
  @JsonProperty(SERIALIZED_NAME_TRANSFER_METHOD)
  @Nonnull
  private TransferMethodEnum transferMethod;

  public static final String SERIALIZED_NAME_URL = "url";
  /**
   * Image URL (when the transfer method is &#x60;remote_url&#x60;)
   */
  @JsonProperty(SERIALIZED_NAME_URL)
  @Nullable
  private String url;

  public static final String SERIALIZED_NAME_UPLOAD_FILE_ID = "upload_file_id";
  /**
   * Uploaded file ID, which must be obtained by uploading through the File Upload API in advance (when the transfer method is &#x60;local_file&#x60;)
   */
  @JsonProperty(SERIALIZED_NAME_UPLOAD_FILE_ID)
  @Nullable
  private String uploadFileId;

}

