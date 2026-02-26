package xyz.f0en1x.tool.dify.model.chat.chat;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/**
 * InputFileObjectLocalFile
 */
@AllArgsConstructor
@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = true)
public class InputFileObjectLocalFile extends InputFileObject {

  private static final long serialVersionUID = 4973364913657270578L;

  public static final String SERIALIZED_NAME_TRANSFER_METHOD = "transfer_method";
  @JsonProperty(SERIALIZED_NAME_TRANSFER_METHOD)
  @Nullable
  private TransferMethodEnum transferMethod;

  public static final String SERIALIZED_NAME_UPLOAD_FILE_ID = "upload_file_id";
  @JsonProperty(SERIALIZED_NAME_UPLOAD_FILE_ID)
  @Nonnull
  private String uploadFileId;

  public InputFileObjectLocalFile() {
    this.transferMethod = TransferMethodEnum.LOCAL_FILE;
  }

}

