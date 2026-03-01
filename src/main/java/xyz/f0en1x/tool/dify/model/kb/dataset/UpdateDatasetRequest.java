package xyz.f0en1x.tool.dify.model.kb.dataset;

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

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * UpdateDatasetRequest
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class UpdateDatasetRequest implements Serializable {

    private static final long serialVersionUID = -3658009098586048717L;

    /**
     * New name for the knowledge base.
     */
    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    /**
     * New description for the knowledge base.
     */
    public static final String SERIALIZED_NAME_DESCRIPTION = "description";
    @JsonProperty(SERIALIZED_NAME_DESCRIPTION)
    @Nullable
    private String description;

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
     * The indexing technique to use.
     */
    public static final String SERIALIZED_NAME_INDEXING_TECHNIQUE = "indexing_technique";
    @JsonProperty(SERIALIZED_NAME_INDEXING_TECHNIQUE)
    @Nullable
    private IndexingTechniqueEnum indexingTechnique;

    @Getter
    @AllArgsConstructor
    public enum PermissionEnum {
        ONLY_ME("only_me"),
        ALL_TEAM_MEMBERS("all_team_members"),
        PARTIAL_MEMBERS("partial_members");

        @JsonValue
        private final String value;

        @JsonCreator
        public static PermissionEnum fromValue(String value) {
            for (PermissionEnum b : PermissionEnum.values()) {
                if (b.value.equalsIgnoreCase(value)) {
                    return b;
                }
            }
            return null;
        }
    }

    /**
     * Access permissions for the knowledge base.
     */
    public static final String SERIALIZED_NAME_PERMISSION = "permission";
    @JsonProperty(SERIALIZED_NAME_PERMISSION)
    @Nullable
    private PermissionEnum permission;

    /**
     * Provider of the embedding model.
     */
    public static final String SERIALIZED_NAME_EMBEDDING_MODEL_PROVIDER = "embedding_model_provider";
    @JsonProperty(SERIALIZED_NAME_EMBEDDING_MODEL_PROVIDER)
    @Nullable
    private String embeddingModelProvider;

    /**
     * Name of the embedding model.
     */
    public static final String SERIALIZED_NAME_EMBEDDING_MODEL = "embedding_model";
    @JsonProperty(SERIALIZED_NAME_EMBEDDING_MODEL)
    @Nullable
    private String embeddingModel;

    /**
     * The retrieval model configuration.
     */
    public static final String SERIALIZED_NAME_RETRIEVAL_MODEL = "retrieval_model";
    @JsonProperty(SERIALIZED_NAME_RETRIEVAL_MODEL)
    @Nullable
    private RetrievalModel retrievalModel;

    /**
     * Configuration for Summary Auto-Gen.
     */
    public static final String SERIALIZED_NAME_SUMMARY_INDEX_SETTING = "summary_index_setting";
    @JsonProperty(SERIALIZED_NAME_SUMMARY_INDEX_SETTING)
    @Nullable
    private SummaryIndexSetting summaryIndexSetting;

    /**
     * List of members for partial_members permission.
     */
    public static final String SERIALIZED_NAME_PARTIAL_MEMBER_LIST = "partial_member_list";
    @JsonProperty(SERIALIZED_NAME_PARTIAL_MEMBER_LIST)
    @Nullable
    private List<UpdateDatasetRequestPartialMemberListInner> partialMemberList = new ArrayList<>();

    public UpdateDatasetRequest addPartialMemberListItem(
        UpdateDatasetRequestPartialMemberListInner partialMemberListItem) {
        if (this.partialMemberList == null) {
            this.partialMemberList = new ArrayList<>();
        }
        this.partialMemberList.add(partialMemberListItem);
        return this;
    }

}
