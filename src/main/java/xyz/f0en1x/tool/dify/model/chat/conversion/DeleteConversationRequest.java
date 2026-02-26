package xyz.f0en1x.tool.dify.model.chat.conversion;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;

/**
 * DeleteConversationRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class DeleteConversationRequest implements Serializable {

  private static final long serialVersionUID = 8077594925927061476L;

  public static final String SERIALIZED_NAME_USER = "user";
  /**
   * The user identifier. **Note**: The Service API does not share conversations created by the WebApp. Conversations created through the API are isolated from those created in the WebApp interface.
   */
  @JsonProperty(SERIALIZED_NAME_USER)
  @Nonnull
  private String user;

}

