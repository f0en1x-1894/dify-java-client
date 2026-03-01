package xyz.f0en1x.tool.dify.model.kb.document;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import xyz.f0en1x.tool.dify.model.kb.common.SummaryIndexSetting;
import xyz.f0en1x.tool.dify.model.kb.model.RetrievalModel;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.Serializable;

/**
 * CreateDocumentByTextRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class CreateDocumentByTextRequest implements Serializable {

    private static final long serialVersionUID = 3568883430825811565L;

    /**
     * Name of the document.
     */
    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nonnull
    private String name;

    /**
     * Full text content of the document.
     */
    public static final String SERIALIZED_NAME_TEXT = "text";
    @JsonProperty(SERIALIZED_NAME_TEXT)
    @Nonnull
    private String text;

    @Getter
    @AllArgsConstructor
    public enum IndexingTechniqueEnum {
        HIGH_QUALITY("high_quality"),
        ECONOMY("economy");

        @JsonValue
        private final String value;

        @JsonCreator
        public static IndexingTechniqueEnum fromValue(String value) {
            for (IndexingTechniqueEnum b : IndexingTechniqueEnum.values()) {
                if (b.value.equalsIgnoreCase(value)) {
                    return b;
                }
            }
            return null;
        }
    }

    /**
     * Indexing technique for the document.
     */
    public static final String SERIALIZED_NAME_INDEXING_TECHNIQUE = "indexing_technique";
    @JsonProperty(SERIALIZED_NAME_INDEXING_TECHNIQUE)
    @Nullable
    private IndexingTechniqueEnum indexingTechnique;

    @Getter
    @AllArgsConstructor
    public enum DocFormEnum {
        TEXT_MODEL("text_model"),
        HIERARCHICAL_MODEL("hierarchical_model"),
        QA_MODEL("qa_model");

        @JsonValue
        private final String value;

        @JsonCreator
        public static DocFormEnum fromValue(String value) {
            for (DocFormEnum b : DocFormEnum.values()) {
                if (b.value.equalsIgnoreCase(value)) {
                    return b;
                }
            }
            return null;
        }
    }

    /**
     * Format of the indexed content.
     */
    public static final String SERIALIZED_NAME_DOC_FORM = "doc_form";
    @JsonProperty(SERIALIZED_NAME_DOC_FORM)
    @Nullable
    private DocFormEnum docForm;

    /**
     * Language of the document, important for Q&amp;A mode.
     */
    public static final String SERIALIZED_NAME_DOC_LANGUAGE = "doc_language";
    @JsonProperty(SERIALIZED_NAME_DOC_LANGUAGE)
    @Nullable
    private String docLanguage;

    /**
     * A set of rules for processing a document, including cleaning and segmentation.
     */
    public static final String SERIALIZED_NAME_PROCESS_RULE = "process_rule";
    @JsonProperty(SERIALIZED_NAME_PROCESS_RULE)
    @Nullable
    private ProcessRule processRule;

    /**
     * The retrieval model configuration.
     */
    public static final String SERIALIZED_NAME_RETRIEVAL_MODEL = "retrieval_model";
    @JsonProperty(SERIALIZED_NAME_RETRIEVAL_MODEL)
    @Nullable
    private RetrievalModel retrievalModel;

    /**
     * Name of the embedding model to use.
     */
    public static final String SERIALIZED_NAME_EMBEDDING_MODEL = "embedding_model";
    @JsonProperty(SERIALIZED_NAME_EMBEDDING_MODEL)
    @Nullable
    private String embeddingModel;

    /**
     * Provider of the embedding model.
     */
    public static final String SERIALIZED_NAME_EMBEDDING_MODEL_PROVIDER = "embedding_model_provider";
    @JsonProperty(SERIALIZED_NAME_EMBEDDING_MODEL_PROVIDER)
    @Nullable
    private String embeddingModelProvider;

    /**
     * Configuration for Summary Auto-Gen.
     */
    public static final String SERIALIZED_NAME_SUMMARY_INDEX_SETTING = "summary_index_setting";
    @JsonProperty(SERIALIZED_NAME_SUMMARY_INDEX_SETTING)
    @Nullable
    private SummaryIndexSetting summaryIndexSetting;

}
