package xyz.f0en1x.tool.dify.model.chat.chat;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;

/**
 * StopChatMessageGenerationRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class StopChatMessageGenerationRequest implements Serializable {

  private static final long serialVersionUID = -4911628744324800693L;

  public static final String SERIALIZED_NAME_USER = "user";
  /**
   * User identifier, must be consistent with the user passed in the send message interface. **Note**: The Service API does not share conversations created by the WebApp. Conversations created through the API are isolated from those created in the WebApp interface.
   */
  @JsonProperty(SERIALIZED_NAME_USER)
  @Nonnull
  private String user;

}

