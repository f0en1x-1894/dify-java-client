package xyz.f0en1x.tool.dify.model.chat.chat;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/**
 * InputFileObjectRemoteUrl
 */
@AllArgsConstructor
@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = true)
public class InputFileObjectRemoteUrl extends InputFileObject {

  private static final long serialVersionUID = -3975327301755139230L;

  public static final String SERIALIZED_NAME_TRANSFER_METHOD = "transfer_method";
  @JsonProperty(SERIALIZED_NAME_TRANSFER_METHOD)
  @Nullable
  private TransferMethodEnum transferMethod;

  public static final String SERIALIZED_NAME_URL = "url";
  @JsonProperty(SERIALIZED_NAME_URL)
  @Nonnull
  private String url;

  public InputFileObjectRemoteUrl() {
    this.transferMethod = TransferMethodEnum.REMOTE_URL;
  }

}

