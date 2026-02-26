package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import java.io.Serializable;

/**
 * ParagraphControlWrapper
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ParagraphControlWrapper implements Serializable {

  private static final long serialVersionUID = -6938291464894832387L;

  public static final String SERIALIZED_NAME_PARAGRAPH = "paragraph";
  @JsonProperty(SERIALIZED_NAME_PARAGRAPH)
  @Nonnull
  private ParagraphControl paragraph;

}

