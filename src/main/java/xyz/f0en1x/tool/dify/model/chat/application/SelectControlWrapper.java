package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;

/**
 * SelectControlWrapper
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class SelectControlWrapper implements Serializable {

  private static final long serialVersionUID = 8277393711674645756L;

  public static final String SERIALIZED_NAME_SELECT = "select";
  @JsonProperty(SERIALIZED_NAME_SELECT)
  @Nonnull
  private SelectControl select;

}

