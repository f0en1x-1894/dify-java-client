package xyz.f0en1x.tool.dify.model.chat.conversion;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * ConversationRenameRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ConversationRenameRequest implements Serializable {

  private static final long serialVersionUID = -2742730754924128925L;

  public static final String SERIALIZED_NAME_NAME = "name";
  /**
   * (Optional) The name of the conversation. Omit if auto_generate is true.
   */
  @JsonProperty(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

  public static final String SERIALIZED_NAME_AUTO_GENERATE = "auto_generate";
  /**
   * (Optional) Automatically generate the title. Default false.
   */
  @JsonProperty(SERIALIZED_NAME_AUTO_GENERATE)
  @Nullable
  private Boolean autoGenerate = false;

  public static final String SERIALIZED_NAME_USER = "user";
  /**
   * The user identifier.
   */
  @JsonProperty(SERIALIZED_NAME_USER)
  @Nonnull
  private String user;

}

