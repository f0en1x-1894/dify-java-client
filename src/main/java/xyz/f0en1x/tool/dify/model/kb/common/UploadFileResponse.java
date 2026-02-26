package xyz.f0en1x.tool.dify.model.kb.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.annotation.Nullable;
import java.io.Serializable;
import java.net.URI;
import java.util.UUID;

/**
 * UploadFileResponse
 */
@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class UploadFileResponse implements Serializable {

    private static final long serialVersionUID = -2021306395166007153L;

    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private UUID id;

    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    public static final String SERIALIZED_NAME_SIZE = "size";
    @JsonProperty(SERIALIZED_NAME_SIZE)
    @Nullable
    private Integer size;

    public static final String SERIALIZED_NAME_EXTENSION = "extension";
    @JsonProperty(SERIALIZED_NAME_EXTENSION)
    @Nullable
    private String extension;

    public static final String SERIALIZED_NAME_URL = "url";
    @JsonProperty(SERIALIZED_NAME_URL)
    @Nullable
    private URI url;

    public static final String SERIALIZED_NAME_DOWNLOAD_URL = "download_url";
    @JsonProperty(SERIALIZED_NAME_DOWNLOAD_URL)
    @Nullable
    private URI downloadUrl;

    public static final String SERIALIZED_NAME_MIME_TYPE = "mime_type";
    @JsonProperty(SERIALIZED_NAME_MIME_TYPE)
    @Nullable
    private String mimeType;

    public static final String SERIALIZED_NAME_CREATED_BY = "created_by";
    @JsonProperty(SERIALIZED_NAME_CREATED_BY)
    @Nullable
    private UUID createdBy;

    public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
    @JsonProperty(SERIALIZED_NAME_CREATED_AT)
    @Nullable
    private Long createdAt;

}
