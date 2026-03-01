package xyz.f0en1x.tool.dify.model.kb.document;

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
import java.util.ArrayList;
import java.util.List;

/**
 * The specific rules to apply, used when mode is 'custom' or 'hierarchical'.
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ProcessRuleRules implements Serializable {

    private static final long serialVersionUID = -1342267045386127708L;

    /**
     * The preprocessing rules to apply.
     */
    public static final String SERIALIZED_NAME_PRE_PROCESSING_RULES = "pre_processing_rules";
    @JsonProperty(SERIALIZED_NAME_PRE_PROCESSING_RULES)
    @Nullable
    private List<PreprocessingRule> preProcessingRules = new ArrayList<>();

    /**
     * Rules for segmenting document content into chunks.
     */
    public static final String SERIALIZED_NAME_SEGMENTATION = "segmentation";
    @JsonProperty(SERIALIZED_NAME_SEGMENTATION)
    @Nullable
    private SegmentationRule segmentation;

    @Getter
    @AllArgsConstructor
    public enum ParentModeEnum {
        FULL_DOC("full-doc"),
        PARAGRAPH("paragraph");

        @JsonValue
        private final String value;

        @JsonCreator
        public static ParentModeEnum fromValue(String value) {
            for (ParentModeEnum b : ParentModeEnum.values()) {
                if (b.value.equalsIgnoreCase(value)) {
                    return b;
                }
            }
            return null;
        }
    }

    /**
     * Retrieval mode for parent chunks in hierarchical mode.
     */
    public static final String SERIALIZED_NAME_PARENT_MODE = "parent_mode";
    @JsonProperty(SERIALIZED_NAME_PARENT_MODE)
    @Nullable
    private ParentModeEnum parentMode;

    /**
     * Rules for segmenting parent chunks into smaller child chunks.
     */
    public static final String SERIALIZED_NAME_SUBCHUNK_SEGMENTATION = "subchunk_segmentation";
    @JsonProperty(SERIALIZED_NAME_SUBCHUNK_SEGMENTATION)
    @Nullable
    private SubChunkSegmentationRule subchunkSegmentation;

    public ProcessRuleRules addPreProcessingRulesItem(PreprocessingRule preProcessingRulesItem) {
        if (this.preProcessingRules == null) {
            this.preProcessingRules = new ArrayList<>();
        }
        this.preProcessingRules.add(preProcessingRulesItem);
        return this;
    }

}
