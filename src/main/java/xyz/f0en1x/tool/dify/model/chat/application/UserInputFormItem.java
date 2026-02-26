package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;

/**
 * UserInputFormItem
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class UserInputFormItem implements Serializable {

  private static final long serialVersionUID = 2868961687804141529L;

  public static final String SERIALIZED_NAME_TEXT_INPUT = "text-input";
  @JsonProperty(SERIALIZED_NAME_TEXT_INPUT)
  @Nonnull
  private TextInputControl textInput;

  public static final String SERIALIZED_NAME_PARAGRAPH = "paragraph";
  @JsonProperty(SERIALIZED_NAME_PARAGRAPH)
  @Nonnull
  private ParagraphControl paragraph;

  public static final String SERIALIZED_NAME_SELECT = "select";
  @JsonProperty(SERIALIZED_NAME_SELECT)
  @Nonnull
  private SelectControl select;

}

