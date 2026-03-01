package xyz.f0en1x.tool.dify.model.kb.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * Configuration for Summary Auto-Gen.
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class SummaryIndexSetting implements Serializable {

    private static final long serialVersionUID = -1474479943993113028L;

    /**
     * Whether to enable Summary Auto-Gen.
     */
    public static final String SERIALIZED_NAME_ENABLE = "enable";
    @JsonProperty(SERIALIZED_NAME_ENABLE)
    @Nonnull
    private Boolean enable;

    /**
     * Name of the model to use for generating summaries.
     */
    public static final String SERIALIZED_NAME_MODEL_NAME = "model_name";
    @JsonProperty(SERIALIZED_NAME_MODEL_NAME)
    @Nullable
    private String modelName;

    /**
     * Provider of the summary model.
     */
    public static final String SERIALIZED_NAME_MODEL_PROVIDER_NAME = "model_provider_name";
    @JsonProperty(SERIALIZED_NAME_MODEL_PROVIDER_NAME)
    @Nullable
    private String modelProviderName;

    /**
     * Prompt template for generating summaries.
     */
    public static final String SERIALIZED_NAME_SUMMARY_PROMPT = "summary_prompt";
    @JsonProperty(SERIALIZED_NAME_SUMMARY_PROMPT)
    @Nullable
    private String summaryPrompt;

}
