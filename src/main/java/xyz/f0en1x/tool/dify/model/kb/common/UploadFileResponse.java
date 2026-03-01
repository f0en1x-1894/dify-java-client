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

    /**
     * The unique identifier of the uploaded file.
     */
    public static final String SERIALIZED_NAME_ID = "id";
    @JsonProperty(SERIALIZED_NAME_ID)
    @Nullable
    private UUID id;

    /**
     * The name of the uploaded file.
     */
    public static final String SERIALIZED_NAME_NAME = "name";
    @JsonProperty(SERIALIZED_NAME_NAME)
    @Nullable
    private String name;

    /**
     * The size of the uploaded file in bytes.
     */
    public static final String SERIALIZED_NAME_SIZE = "size";
    @JsonProperty(SERIALIZED_NAME_SIZE)
    @Nullable
    private Integer size;

    /**
     * The file extension.
     */
    public static final String SERIALIZED_NAME_EXTENSION = "extension";
    @JsonProperty(SERIALIZED_NAME_EXTENSION)
    @Nullable
    private String extension;

    /**
     * Preview URL for the file.
     */
    public static final String SERIALIZED_NAME_URL = "url";
    @JsonProperty(SERIALIZED_NAME_URL)
    @Nullable
    private URI url;

    /**
     * Download URL for the file.
     */
    public static final String SERIALIZED_NAME_DOWNLOAD_URL = "download_url";
    @JsonProperty(SERIALIZED_NAME_DOWNLOAD_URL)
    @Nullable
    private URI downloadUrl;

    /**
     * The MIME type of the file.
     */
    public static final String SERIALIZED_NAME_MIME_TYPE = "mime_type";
    @JsonProperty(SERIALIZED_NAME_MIME_TYPE)
    @Nullable
    private String mimeType;

    /**
     * The user ID who uploaded the file.
     */
    public static final String SERIALIZED_NAME_CREATED_BY = "created_by";
    @JsonProperty(SERIALIZED_NAME_CREATED_BY)
    @Nullable
    private UUID createdBy;

    /**
     * The timestamp when the file was uploaded.
     */
    public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
    @JsonProperty(SERIALIZED_NAME_CREATED_AT)
    @Nullable
    private Long createdAt;

}
