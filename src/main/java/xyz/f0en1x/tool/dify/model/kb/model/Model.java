package xyz.f0en1x.tool.dify.model.kb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Model
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class Model implements Serializable {

    private static final long serialVersionUID = 140607617614627027L;

    public static final String SERIALIZED_NAME_MODEL = "model";
    @JsonProperty(SERIALIZED_NAME_MODEL)
    @Nullable
    private String model;

    public static final String SERIALIZED_NAME_LABEL = "label";
    @JsonProperty(SERIALIZED_NAME_LABEL)
    @Nullable
    private Map<String, String> label = new HashMap<>();

    public static final String SERIALIZED_NAME_MODEL_TYPE = "model_type";
    @JsonProperty(SERIALIZED_NAME_MODEL_TYPE)
    @Nullable
    private String modelType;

    public static final String SERIALIZED_NAME_FEATURES = "features";
    @JsonProperty(SERIALIZED_NAME_FEATURES)
    @Nullable
    private List<String> features;

    public static final String SERIALIZED_NAME_FETCH_FROM = "fetch_from";
    @JsonProperty(SERIALIZED_NAME_FETCH_FROM)
    @Nullable
    private String fetchFrom;

    public static final String SERIALIZED_NAME_MODEL_PROPERTIES = "model_properties";
    @JsonProperty(SERIALIZED_NAME_MODEL_PROPERTIES)
    @Nullable
    private ModelModelProperties modelProperties;

    public static final String SERIALIZED_NAME_DEPRECATED = "deprecated";
    @JsonProperty(SERIALIZED_NAME_DEPRECATED)
    @Nullable
    private Boolean deprecated;

    public static final String SERIALIZED_NAME_STATUS = "status";
    @JsonProperty(SERIALIZED_NAME_STATUS)
    @Nullable
    private String status;

    public static final String SERIALIZED_NAME_LOAD_BALANCING_ENABLED = "load_balancing_enabled";
    @JsonProperty(SERIALIZED_NAME_LOAD_BALANCING_ENABLED)
    @Nullable
    private Boolean loadBalancingEnabled;

    public Model putLabelItem(String key, String labelItem) {
        if (this.label == null) {
            this.label = new HashMap<>();
        }
        this.label.put(key, labelItem);
        return this;
    }

    public Model addFeaturesItem(String featuresItem) {
        if (this.features == null) {
            this.features = new ArrayList<>();
        }
        this.features.add(featuresItem);
        return this;
    }
}
