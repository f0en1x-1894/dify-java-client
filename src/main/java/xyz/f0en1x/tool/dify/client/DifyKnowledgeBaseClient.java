package xyz.f0en1x.tool.dify.client;

import okhttp3.OkHttpClient;
import xyz.f0en1x.tool.dify.api.kb.ChunksApi;
import xyz.f0en1x.tool.dify.api.kb.DatasetsApi;
import xyz.f0en1x.tool.dify.api.kb.DocumentsApi;
import xyz.f0en1x.tool.dify.api.kb.MetadataTagsApi;
import xyz.f0en1x.tool.dify.api.kb.ModelsApi;
import xyz.f0en1x.tool.dify.config.DifyApiProperties;

/**
 * Dify 知识库客户端接口
 * 包含知识库相关的功能
 *
 * @author f0en1x
 */
public class DifyKnowledgeBaseClient extends BaseClient {

    private final ChunksApi chunksApi;

    private final DatasetsApi datasetsApi;

    private final DocumentsApi documentsApi;

    private final MetadataTagsApi metadataTagsApi;

    private final ModelsApi modelsApi;

    public DifyKnowledgeBaseClient(DifyApiProperties properties) {
        this.chunksApi = createService(ChunksApi.class, properties);
        this.datasetsApi = createService(DatasetsApi.class, properties);
        this.documentsApi = createService(DocumentsApi.class, properties);
        this.metadataTagsApi = createService(MetadataTagsApi.class, properties);
        this.modelsApi = createService(ModelsApi.class, properties);
    }

    public DifyKnowledgeBaseClient(String baseUrl, OkHttpClient httpClient) {
        this.chunksApi = createService(ChunksApi.class, baseUrl, httpClient);
        this.datasetsApi = createService(DatasetsApi.class, baseUrl, httpClient);
        this.documentsApi = createService(DocumentsApi.class, baseUrl, httpClient);
        this.metadataTagsApi = createService(MetadataTagsApi.class, baseUrl, httpClient);
        this.modelsApi = createService(ModelsApi.class, baseUrl, httpClient);
    }

}
