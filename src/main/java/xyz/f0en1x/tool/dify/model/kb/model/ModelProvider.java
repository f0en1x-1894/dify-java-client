package xyz.f0en1x.tool.dify.model.kb.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ModelProvider
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class ModelProvider implements Serializable {

    private static final long serialVersionUID = 8766537156677094517L;

    public static final String SERIALIZED_NAME_PROVIDER = "provider";
    @JsonProperty(SERIALIZED_NAME_PROVIDER)
    @Nullable
    private String provider;

    public static final String SERIALIZED_NAME_LABEL = "label";
    @JsonProperty(SERIALIZED_NAME_LABEL)
    @Nullable
    private Map<String, String> label = new HashMap<>();

    public static final String SERIALIZED_NAME_ICON_SMALL = "icon_small";
    @JsonProperty(SERIALIZED_NAME_ICON_SMALL)
    @Nullable
    private Map<String, URI> iconSmall = new HashMap<>();

    public static final String SERIALIZED_NAME_ICON_LARGE = "icon_large";
    @JsonProperty(SERIALIZED_NAME_ICON_LARGE)
    @Nullable
    private Map<String, URI> iconLarge = new HashMap<>();

    public static final String SERIALIZED_NAME_STATUS = "status";
    @JsonProperty(SERIALIZED_NAME_STATUS)
    @Nullable
    private String status;

    public static final String SERIALIZED_NAME_MODELS = "models";
    @JsonProperty(SERIALIZED_NAME_MODELS)
    @Nullable
    private List<Model> models = new ArrayList<>();

    public ModelProvider putLabelItem(String key, String labelItem) {
        if (this.label == null) {
            this.label = new HashMap<>();
        }
        this.label.put(key, labelItem);
        return this;
    }

    public ModelProvider putIconSmallItem(String key, URI iconSmallItem) {
        if (this.iconSmall == null) {
            this.iconSmall = new HashMap<>();
        }
        this.iconSmall.put(key, iconSmallItem);
        return this;
    }

    public ModelProvider putIconLargeItem(String key, URI iconLargeItem) {
        if (this.iconLarge == null) {
            this.iconLarge = new HashMap<>();
        }
        this.iconLarge.put(key, iconLargeItem);
        return this;
    }

    public ModelProvider addModelsItem(Model modelsItem) {
        if (this.models == null) {
            this.models = new ArrayList<>();
        }
        this.models.add(modelsItem);
        return this;
    }
}
