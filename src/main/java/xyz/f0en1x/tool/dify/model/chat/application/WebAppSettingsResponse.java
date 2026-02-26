package xyz.f0en1x.tool.dify.model.chat.application;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * WebAppSettingsResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class WebAppSettingsResponse implements Serializable {

  private static final long serialVersionUID = 5520263278163497931L;

  public static final String SERIALIZED_NAME_TITLE = "title";
  @JsonProperty(SERIALIZED_NAME_TITLE)
  @Nullable
  private String title;

  public static final String SERIALIZED_NAME_CHAT_COLOR_THEME = "chat_color_theme";
  @JsonProperty(SERIALIZED_NAME_CHAT_COLOR_THEME)
  @Nullable
  private String chatColorTheme;

  public static final String SERIALIZED_NAME_CHAT_COLOR_THEME_INVERTED = "chat_color_theme_inverted";
  @JsonProperty(SERIALIZED_NAME_CHAT_COLOR_THEME_INVERTED)
  @Nullable
  private Boolean chatColorThemeInverted;

  /**
   * Gets or Sets iconType
   */
  @Getter
  @AllArgsConstructor
  public enum IconTypeEnum {
    EMOJI("emoji"),
    IMAGE("image");

    @JsonValue
    private final String value;

    @JsonCreator
    public static IconTypeEnum fromValue(String value) {
      for (IconTypeEnum b : IconTypeEnum.values()) {
        if (b.value.equalsIgnoreCase(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

  }

  public static final String SERIALIZED_NAME_ICON_TYPE = "icon_type";
  @JsonProperty(SERIALIZED_NAME_ICON_TYPE)
  @Nullable
  private IconTypeEnum iconType;

  public static final String SERIALIZED_NAME_ICON = "icon";
  @JsonProperty(SERIALIZED_NAME_ICON)
  @Nullable
  private String icon;

  public static final String SERIALIZED_NAME_ICON_BACKGROUND = "icon_background";
  @JsonProperty(SERIALIZED_NAME_ICON_BACKGROUND)
  @Nullable
  private String iconBackground;

  public static final String SERIALIZED_NAME_ICON_URL = "icon_url";
  @JsonProperty(SERIALIZED_NAME_ICON_URL)
  @Nullable
  private String iconUrl;

  public static final String SERIALIZED_NAME_DESCRIPTION = "description";
  @JsonProperty(SERIALIZED_NAME_DESCRIPTION)
  @Nullable
  private String description;

  public static final String SERIALIZED_NAME_COPYRIGHT = "copyright";
  @JsonProperty(SERIALIZED_NAME_COPYRIGHT)
  @Nullable
  private String copyright;

  public static final String SERIALIZED_NAME_PRIVACY_POLICY = "privacy_policy";
  @JsonProperty(SERIALIZED_NAME_PRIVACY_POLICY)
  @Nullable
  private String privacyPolicy;

  public static final String SERIALIZED_NAME_CUSTOM_DISCLAIMER = "custom_disclaimer";
  @JsonProperty(SERIALIZED_NAME_CUSTOM_DISCLAIMER)
  @Nullable
  private String customDisclaimer;

  public static final String SERIALIZED_NAME_DEFAULT_LANGUAGE = "default_language";
  @JsonProperty(SERIALIZED_NAME_DEFAULT_LANGUAGE)
  @Nullable
  private String defaultLanguage;

  public static final String SERIALIZED_NAME_SHOW_WORKFLOW_STEPS = "show_workflow_steps";
  @JsonProperty(SERIALIZED_NAME_SHOW_WORKFLOW_STEPS)
  @Nullable
  private Boolean showWorkflowSteps;

  public static final String SERIALIZED_NAME_USE_ICON_AS_ANSWER_ICON = "use_icon_as_answer_icon";
  @JsonProperty(SERIALIZED_NAME_USE_ICON_AS_ANSWER_ICON)
  @Nullable
  private Boolean useIconAsAnswerIcon;

}

