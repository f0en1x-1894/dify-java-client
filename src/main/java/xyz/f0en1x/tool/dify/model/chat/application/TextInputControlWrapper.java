package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;

/**
 * TextInputControlWrapper
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class TextInputControlWrapper implements Serializable {

  private static final long serialVersionUID = 4429554146303662272L;

  public static final String SERIALIZED_NAME_TEXT_INPUT = "text-input";
  @JsonProperty(SERIALIZED_NAME_TEXT_INPUT)
  @Nonnull
  private TextInputControl textInput;

}

