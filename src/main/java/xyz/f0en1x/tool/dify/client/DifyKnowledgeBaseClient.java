package xyz.f0en1x.tool.dify.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import xyz.f0en1x.tool.dify.api.kb.ChunksApi;
import xyz.f0en1x.tool.dify.api.kb.DatasetsApi;
import xyz.f0en1x.tool.dify.api.kb.DocumentsApi;
import xyz.f0en1x.tool.dify.api.kb.MetadataTagsApi;
import xyz.f0en1x.tool.dify.api.kb.ModelsApi;
import xyz.f0en1x.tool.dify.config.DifyApiProperties;
import xyz.f0en1x.tool.dify.model.kb.chunk.ChildChunkListResponse;
import xyz.f0en1x.tool.dify.model.kb.chunk.ChildChunkResponse;
import xyz.f0en1x.tool.dify.model.kb.chunk.CreateChildChunkRequest;
import xyz.f0en1x.tool.dify.model.kb.chunk.CreateSegmentsRequest;
import xyz.f0en1x.tool.dify.model.kb.chunk.SegmentDetailResponse;
import xyz.f0en1x.tool.dify.model.kb.chunk.SegmentListResponse;
import xyz.f0en1x.tool.dify.model.kb.chunk.SegmentPaginatedResponse;
import xyz.f0en1x.tool.dify.model.kb.chunk.UpdateChildChunkRequest;
import xyz.f0en1x.tool.dify.model.kb.chunk.UpdateSegmentRequest;
import xyz.f0en1x.tool.dify.model.kb.dataset.CreateDatasetRequest;
import xyz.f0en1x.tool.dify.model.kb.dataset.Dataset;
import xyz.f0en1x.tool.dify.model.kb.dataset.DatasetDetail;
import xyz.f0en1x.tool.dify.model.kb.dataset.DatasetListResponse;
import xyz.f0en1x.tool.dify.model.kb.dataset.UpdateDatasetRequest;
import xyz.f0en1x.tool.dify.model.kb.document.BatchUpdateDocumentStatus200Response;
import xyz.f0en1x.tool.dify.model.kb.document.BatchUpdateDocumentStatusRequest;
import xyz.f0en1x.tool.dify.model.kb.document.CreateDocumentByFileRequestData;
import xyz.f0en1x.tool.dify.model.kb.document.CreateDocumentByTextRequest;
import xyz.f0en1x.tool.dify.model.kb.document.DocumentCreationResponse;
import xyz.f0en1x.tool.dify.model.kb.document.DocumentDetail;
import xyz.f0en1x.tool.dify.model.kb.document.DocumentListResponse;
import xyz.f0en1x.tool.dify.model.kb.document.GetDocumentIndexingStatus200Response;
import xyz.f0en1x.tool.dify.model.kb.document.UpdateDocumentByFileRequestData;
import xyz.f0en1x.tool.dify.model.kb.document.UpdateDocumentByTextRequest;
import xyz.f0en1x.tool.dify.model.kb.meta.BindTagsToDatasetRequest;
import xyz.f0en1x.tool.dify.model.kb.meta.CreateKnowledgeTagRequest;
import xyz.f0en1x.tool.dify.model.kb.meta.DeleteKnowledgeTagRequest;
import xyz.f0en1x.tool.dify.model.kb.meta.QueryDatasetTags200Response;
import xyz.f0en1x.tool.dify.model.kb.meta.Tag;
import xyz.f0en1x.tool.dify.model.kb.meta.UnbindTagFromDatasetRequest;
import xyz.f0en1x.tool.dify.model.kb.meta.UpdateKnowledgeTagRequest;
import xyz.f0en1x.tool.dify.model.kb.model.GetAvailableEmbeddingModels200Response;
import xyz.f0en1x.tool.dify.model.kb.model.RetrieveRequest;
import xyz.f0en1x.tool.dify.model.kb.model.RetrieveResponse;
import xyz.f0en1x.tool.dify.validation.ValidationUtils;

import java.util.List;
import java.util.UUID;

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

    // ==================== Dataset Methods ====================

    /**
     * 创建空知识库
     *
     * @param request 创建知识库请求对象
     * @return 创建成功的知识库对象
     */
    public Dataset createEmptyDataset(CreateDatasetRequest request) {
        ValidationUtils.validate(request);
        return executeSync(datasetsApi.createDataset(request));
    }

    /**
     * 修改知识库详情
     *
     * @param datasetId 知识库ID
     * @param request   修改知识库请求参数
     * @return 知识库详情
     */
    public DatasetDetail updateDataset(UUID datasetId, UpdateDatasetRequest request) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validate(request);
        return executeSync(datasetsApi.updateDataset(datasetId, request));
    }

    /**
     * 知识库列表
     *
     * @param keyword   搜索关键词
     * @param tagIds    标签ID列表
     * @param page      页码
     * @param limit     每页限制
     * @param includeAll 是否包含所有数据集
     * @return 数据集列表
     */
    public DatasetListResponse listDatasets(String keyword, List<String> tagIds, Integer page, Integer limit,
        Boolean includeAll) {

        return executeSync(datasetsApi.listDatasets(keyword, tagIds, page, limit, includeAll));
    }

    /**
     * 获取知识库详情
     *
     * @param datasetId 知识库ID
     * @return 知识库详情
     */
    public DatasetDetail getDatasetDetail(UUID datasetId) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        return executeSync(datasetsApi.getDatasetDetail(datasetId));
    }

    /**
     * 删除知识库
     *
     * @param datasetId 知识库ID
     */
    public void deleteDataset(UUID datasetId) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        executeSync(datasetsApi.deleteDataset(datasetId));
    }

    /**
     * 检索知识库
     *
     * @param datasetId 知识库ID
     * @param request   检索请求参数
     * @return 检索响应
     */
    public RetrieveResponse retrieveSegments(UUID datasetId, RetrieveRequest request) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validate(request);
        ValidationUtils.validateNonBlank(request.getQuery(), "query");
        return executeSync(datasetsApi.retrieveSegments(datasetId, request));
    }

    // ==================== Document Methods ====================

    /**
     * 通过文本创建文档
     *
     * @param datasetId 知识库ID
     * @param request   创建文档请求参数
     * @return 文档详情
     */
    public DocumentCreationResponse createDocumentByText(UUID datasetId, CreateDocumentByTextRequest request) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validate(request);
        return executeSync(documentsApi.createDocumentFromText(datasetId, request));
    }

    /**
     * 通过文件创建文档
     *
     * @param datasetId 知识库ID
     * @param fileName  文件名
     * @param fileData  文件数据
     * @param request   创建文档请求参数
     * @return 文档详情
     */
    public DocumentCreationResponse createDocumentByFile(UUID datasetId, String fileName, byte[] fileData,
        CreateDocumentByFileRequestData request) throws JsonProcessingException {

        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(fileData, "fileData");
        ValidationUtils.validate(request);
        String requestJson = objectMapper.writeValueAsString(request);
        RequestBody fileRequestBody = RequestBody.create(fileData, MediaType.parse("application/octet-stream"));
        MultipartBody.Part filePart = MultipartBody.Part.createFormData("file", fileName, fileRequestBody);
        return executeSync(documentsApi.createDocumentFromFile(datasetId, requestJson, filePart));
    }

    /**
     * 通过文本更新文档
     *
     * @param datasetId  知识库ID
     * @param documentId 文档ID
     * @param request    更新文档请求参数
     * @return 文档详情
     */
    public DocumentCreationResponse updateDocumentByText(UUID datasetId, UUID documentId, UpdateDocumentByTextRequest request) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        ValidationUtils.validateNonNull(request, "request");
        return executeSync(documentsApi.updateDocumentByText(datasetId, documentId, request));
    }

    /**
     * 通过文件更新文档
     *
     * @param datasetId  知识库ID
     * @param documentId 文档ID
     * @param fileName   文件名
     * @param fileData   文件数据
     * @param request    更新文档请求参数
     * @return 文档详情
     */
    public DocumentCreationResponse updateDocumentByFile(UUID datasetId, UUID documentId, String fileName,
        byte[] fileData, UpdateDocumentByFileRequestData request) throws JsonProcessingException {

        ValidationUtils.validate(request);
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        ValidationUtils.validateNonNull(fileData, "fileData");
        String requestJson = objectMapper.writeValueAsString(request);
        RequestBody fileRequestBody = RequestBody.create(fileData, MediaType.parse("application/octet-stream"));
        MultipartBody.Part filePart = MultipartBody.Part.createFormData("file", fileName, fileRequestBody);
        return executeSync(documentsApi.updateDocumentByFile(datasetId, documentId, requestJson, filePart));
    }

    /**
     * 获取文档嵌入状态（进度）
     *
     * @param datasetId 知识库ID
     * @param batch     上传文档的批次号
     * @return 文档索引状态信息
     */
    public GetDocumentIndexingStatus200Response getDocumentIndexingStatus(UUID datasetId, String batch) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonBlank(batch, "batch");
        return executeSync(documentsApi.getDocumentIndexingStatus(datasetId, batch));
    }

    /**
     * 删除文档
     *
     * @param datasetId  知识库ID
     * @param documentId 文档ID
     */
    public void deleteDocument(UUID datasetId, UUID documentId) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        executeSync(documentsApi.deleteDocument(datasetId, documentId));
    }

    /**
     * 获取文档详情
     *
     * @param datasetId  知识库ID
     * @param documentId 文档ID
     * @param metadata   元数据过滤
     * @return 文档详情
     */
    public DocumentDetail getDocumentDetail(UUID datasetId, UUID documentId, String metadata) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        return executeSync(documentsApi.getDocumentDetail(datasetId, documentId, metadata));
    }

    /**
     * 知识库文档列表
     *
     * @param datasetId 知识库ID
     * @param keyword   搜索关键词
     * @param page      页码
     * @param limit     返回条数
     * @return 文档列表响应
     */
    public DocumentListResponse listDocuments(UUID datasetId, String keyword, Integer page, Integer limit) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        return executeSync(documentsApi.listDocuments(datasetId, keyword, page, limit));
    }

    /**
     * 批量更新文档状态
     *
     * @param datasetId 知识库ID
     * @param action    操作类型（enable/disable/archive）
     * @param request   请求参数
     * @return 批量更新响应
     */
    public BatchUpdateDocumentStatus200Response batchUpdateDocumentStatus(UUID datasetId, String action,
        BatchUpdateDocumentStatusRequest request) {

        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonBlank(action, "action");
        ValidationUtils.validate(request);
        return executeSync(documentsApi.batchUpdateDocumentStatus(datasetId, action, request));
    }

    // ==================== Chunk Methods ====================

    /**
     * 新增分段
     *
     * @param datasetId  知识库ID
     * @param documentId 文档ID
     * @param request    新增分段请求参数
     * @return 分段响应
     */
    public SegmentListResponse createSegments(UUID datasetId, UUID documentId, CreateSegmentsRequest request) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        ValidationUtils.validate(request);
        return executeSync(chunksApi.createSegments(datasetId, documentId, request));
    }

    /**
     * 更新文档分段
     *
     * @param datasetId  知识库ID
     * @param documentId 文档ID
     * @param segmentId  文档分段ID
     * @param request    更新分段请求参数
     * @return 分段更新响应
     */
    public SegmentDetailResponse updateSegment(UUID datasetId, UUID documentId, UUID segmentId,
        UpdateSegmentRequest request) {

        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        ValidationUtils.validateNonNull(segmentId, "segmentId");
        ValidationUtils.validate(request);
        return executeSync(chunksApi.updateSegment(datasetId, documentId, segmentId, request));
    }

    /**
     * 查询文档分段
     *
     * @param datasetId  知识库ID
     * @param documentId 文档ID
     * @param keyword    搜索关键词
     * @param status     搜索状态
     * @param page       页码
     * @param limit      返回条数
     * @return 分段列表响应
     */
    public SegmentPaginatedResponse listSegments(UUID datasetId, UUID documentId, String keyword, String status,
        Integer page, Integer limit) {

        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        return executeSync(chunksApi.listSegments(datasetId, documentId, keyword, status, page, limit));
    }

    /**
     * 获取分段详情
     *
     * @param datasetId  知识库ID
     * @param documentId 文档ID
     * @param segmentId  分段ID
     * @return 分段详情
     */
    public SegmentDetailResponse getSegmentDetail(UUID datasetId, UUID documentId, UUID segmentId) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        ValidationUtils.validateNonNull(segmentId, "segmentId");
        return executeSync(chunksApi.getSegmentDetail(datasetId, documentId, segmentId));
    }

    /**
     * 删除文档分段
     *
     * @param datasetId  知识库ID
     * @param documentId 文档ID
     * @param segmentId  文档分段ID
     */
    public void deleteSegment(UUID datasetId, UUID documentId, UUID segmentId) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        ValidationUtils.validateNonNull(segmentId, "segmentId");
        executeSync(chunksApi.deleteSegment(datasetId, documentId, segmentId));
    }

    // ==================== Child Chunk Methods ====================

    /**
     * 新增文档子分段
     *
     * @param datasetId  知识库ID
     * @param documentId 文档ID
     * @param segmentId  分段ID
     * @param request    新增子分段请求参数
     * @return 子分段响应
     */
    public ChildChunkResponse createChildChunk(UUID datasetId, UUID documentId, UUID segmentId,
        CreateChildChunkRequest request) {

        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        ValidationUtils.validateNonNull(segmentId, "segmentId");
        ValidationUtils.validate(request);
        return executeSync(chunksApi.createChildChunk(datasetId, documentId, segmentId, request));
    }

    /**
     * 更新文档子分段
     *
     * @param datasetId    知识库ID
     * @param documentId   文档ID
     * @param segmentId    分段ID
     * @param childChunkId 子分段ID
     * @param request      更新子分段请求参数
     * @return 子分段响应
     */
    public ChildChunkResponse updateChildChunk(UUID datasetId, UUID documentId, UUID segmentId, UUID childChunkId,
        UpdateChildChunkRequest request) {

        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        ValidationUtils.validateNonNull(segmentId, "segmentId");
        ValidationUtils.validateNonNull(childChunkId, "childChunkId");
        ValidationUtils.validate(request);
        return executeSync(chunksApi.updateChildChunk(datasetId, documentId, segmentId, childChunkId, request));
    }

    /**
     * 查询文档子分段
     *
     * @param datasetId  知识库ID
     * @param documentId 文档ID
     * @param segmentId  分段ID
     * @param keyword    搜索关键词
     * @param page       页码
     * @param limit      每页数量
     * @return 子分段列表响应
     */
    public ChildChunkListResponse getChildChunks(UUID datasetId, UUID documentId, UUID segmentId, String keyword,
        Integer page, Integer limit) {

        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        ValidationUtils.validateNonNull(segmentId, "segmentId");
        return executeSync(chunksApi.getChildChunks(datasetId, documentId, segmentId, keyword, page, limit));
    }

    /**
     * 删除文档子分段
     *
     * @param datasetId    知识库ID
     * @param documentId   文档ID
     * @param segmentId    分段ID
     * @param childChunkId 子分段ID
     */
    public void deleteChildChunk(UUID datasetId, UUID documentId, UUID segmentId, UUID childChunkId) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        ValidationUtils.validateNonNull(documentId, "documentId");
        ValidationUtils.validateNonNull(segmentId, "segmentId");
        ValidationUtils.validateNonNull(childChunkId, "childChunkId");
        executeSync(chunksApi.deleteChildChunk(datasetId, documentId, segmentId, childChunkId));
    }

    // ==================== Tag Methods ====================

    /**
     * 创建新标签
     *
     * @param request 创建标签请求参数
     * @return 标签响应
     */
    public Tag createKnowledgeTag(CreateKnowledgeTagRequest request) {
        ValidationUtils.validate(request);
        return executeSync(metadataTagsApi.createKnowledgeTag(request));
    }

    /**
     * 获取标签列表
     *
     * @return 标签列表响应
     */
    public List<Tag> getKnowledgeTags() {
        return executeSync(metadataTagsApi.getKnowledgeTags());
    }

    /**
     * 修改标签名称
     *
     * @param request 修改标签请求参数
     * @return 标签响应
     */
    public Tag updateKnowledgeTag(UpdateKnowledgeTagRequest request) {
        ValidationUtils.validate(request);
        return executeSync(metadataTagsApi.updateKnowledgeTag(request));
    }

    /**
     * 删除标签
     *
     * @param request 删除标签请求参数
     */
    public void deleteKnowledgeTag(DeleteKnowledgeTagRequest request) {
        ValidationUtils.validate(request);
        executeSync(metadataTagsApi.deleteKnowledgeTag(request));
    }

    /**
     * 绑定知识库到标签
     *
     * @param request 绑定标签请求参数
     */
    public void bindTagsToDataset(BindTagsToDatasetRequest request) {
        ValidationUtils.validate(request);
        executeSync(metadataTagsApi.bindTagsToDataset(request));
    }

    /**
     * 解绑知识库和标签
     *
     * @param request 解绑标签请求参数
     */
    public void unbindTagFromDataset(UnbindTagFromDatasetRequest request) {
        ValidationUtils.validate(request);
        executeSync(metadataTagsApi.unbindTagFromDataset(request));
    }

    /**
     * 查询知识库已绑定的标签
     *
     * @param datasetId 知识库ID
     * @return 标签列表响应
     */
    public QueryDatasetTags200Response queryDatasetTags(UUID datasetId) {
        ValidationUtils.validateNonNull(datasetId, "datasetId");
        return executeSync(metadataTagsApi.queryDatasetTags(datasetId));
    }

    // ==================== Model Methods ====================

    /**
     * 获取嵌入模型列表
     *
     * @return 嵌入模型列表响应
     */
    public GetAvailableEmbeddingModels200Response getAvailableEmbeddingModels() {
        return executeSync(modelsApi.getAvailableEmbeddingModels());
    }

}
