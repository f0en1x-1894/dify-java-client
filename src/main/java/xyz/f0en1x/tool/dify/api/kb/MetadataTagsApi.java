package xyz.f0en1x.tool.dify.api.kb;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;
import xyz.f0en1x.tool.dify.model.kb.document.BatchUpdateDocumentStatus200Response;
import xyz.f0en1x.tool.dify.model.kb.meta.BindTagsToDatasetRequest;
import xyz.f0en1x.tool.dify.model.kb.meta.CreateKnowledgeTagRequest;
import xyz.f0en1x.tool.dify.model.kb.meta.DeleteKnowledgeTagRequest;
import xyz.f0en1x.tool.dify.model.kb.meta.QueryDatasetTags200Response;
import xyz.f0en1x.tool.dify.model.kb.meta.Tag;
import xyz.f0en1x.tool.dify.model.kb.meta.UnbindTagFromDatasetRequest;
import xyz.f0en1x.tool.dify.model.kb.meta.UpdateKnowledgeTagRequest;

import java.util.List;
import java.util.UUID;

public interface MetadataTagsApi {
    /**
     * Bind Dataset to Knowledge Base Type Tag
     * Binds one or more tags to a specific knowledge base.
     *
     * @param bindTagsToDatasetRequest (optional)
     * @return Call&lt;BatchUpdateDocumentStatus200Response&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/tags/binding")
    Call<BatchUpdateDocumentStatus200Response> bindTagsToDataset(
        @Body BindTagsToDatasetRequest bindTagsToDatasetRequest
    );

    /**
     * Bind Dataset to Knowledge Base Type Tag
     * Binds one or more tags to a specific knowledge base.
     *
     * @param bindTagsToDatasetRequest (optional)
     * @return Call&lt;BatchUpdateDocumentStatus200Response&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/tags/binding")
    Call<BatchUpdateDocumentStatus200Response> bindTagsToDataset_0(
        @Body BindTagsToDatasetRequest bindTagsToDatasetRequest
    );

    /**
     * Create New Knowledge Base Type Tag
     * Creates a new tag that can be used to categorize knowledge bases.
     *
     * @param createKnowledgeTagRequest (optional)
     * @return Call&lt;Tag&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/tags")
    Call<Tag> createKnowledgeTag(
        @Body CreateKnowledgeTagRequest createKnowledgeTagRequest
    );

    /**
     * Create New Knowledge Base Type Tag
     * Creates a new tag that can be used to categorize knowledge bases.
     *
     * @param createKnowledgeTagRequest (optional)
     * @return Call&lt;Tag&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/tags")
    Call<Tag> createKnowledgeTag_0(
        @Body CreateKnowledgeTagRequest createKnowledgeTagRequest
    );

    /**
     * Delete Knowledge Base Type Tag
     * Deletes a tag. The tag must not be bound to any knowledge bases.
     *
     * @param deleteKnowledgeTagRequest (optional)
     * @return Call&lt;BatchUpdateDocumentStatus200Response&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @DELETE("datasets/tags")
    Call<BatchUpdateDocumentStatus200Response> deleteKnowledgeTag(
        @Body DeleteKnowledgeTagRequest deleteKnowledgeTagRequest
    );

    /**
     * Delete Knowledge Base Type Tag
     * Deletes a tag. The tag must not be bound to any knowledge bases.
     *
     * @param deleteKnowledgeTagRequest (optional)
     * @return Call&lt;BatchUpdateDocumentStatus200Response&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @DELETE("datasets/tags")
    Call<BatchUpdateDocumentStatus200Response> deleteKnowledgeTag_0(
        @Body DeleteKnowledgeTagRequest deleteKnowledgeTagRequest
    );

    /**
     * Get Knowledge Base Type Tags
     * Retrieves a list of all available knowledge base tags.
     *
     * @return Call&lt;List&lt;Tag&gt;&gt;
     */
    @GET("datasets/tags")
    Call<List<Tag>> getKnowledgeTags();


    /**
     * Get Knowledge Base Type Tags
     * Retrieves a list of all available knowledge base tags.
     *
     * @return Call&lt;List&lt;Tag&gt;&gt;
     */
    @GET("datasets/tags")
    Call<List<Tag>> getKnowledgeTags_0();


    /**
     * Query Tags Bound to a Dataset
     * Retrieves all tags that are currently bound to a specific dataset.
     *
     * @param datasetId The ID of the dataset. (required)
     * @return Call&lt;QueryDatasetTags200Response&gt;
     */
    @GET("datasets/{dataset_id}/tags")
    Call<QueryDatasetTags200Response> queryDatasetTags(
        @Path("dataset_id") UUID datasetId
    );

    /**
     * Query Tags Bound to a Dataset
     * Retrieves all tags that are currently bound to a specific dataset.
     *
     * @param datasetId The ID of the dataset. (required)
     * @return Call&lt;QueryDatasetTags200Response&gt;
     */
    @GET("datasets/{dataset_id}/tags")
    Call<QueryDatasetTags200Response> queryDatasetTags_0(
        @Path("dataset_id") UUID datasetId
    );

    /**
     * Unbind Dataset and Knowledge Base Type Tag
     * Unbinds a specific tag from a knowledge base.
     *
     * @param unbindTagFromDatasetRequest (optional)
     * @return Call&lt;BatchUpdateDocumentStatus200Response&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/tags/unbinding")
    Call<BatchUpdateDocumentStatus200Response> unbindTagFromDataset(
        @Body UnbindTagFromDatasetRequest unbindTagFromDatasetRequest
    );

    /**
     * Unbind Dataset and Knowledge Base Type Tag
     * Unbinds a specific tag from a knowledge base.
     *
     * @param unbindTagFromDatasetRequest (optional)
     * @return Call&lt;BatchUpdateDocumentStatus200Response&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/tags/unbinding")
    Call<BatchUpdateDocumentStatus200Response> unbindTagFromDataset_0(
        @Body UnbindTagFromDatasetRequest unbindTagFromDatasetRequest
    );

    /**
     * Modify Knowledge Base Type Tag Name
     * Updates the name of an existing tag.
     *
     * @param updateKnowledgeTagRequest (optional)
     * @return Call&lt;Tag&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @PATCH("datasets/tags")
    Call<Tag> updateKnowledgeTag(
        @Body UpdateKnowledgeTagRequest updateKnowledgeTagRequest
    );

    /**
     * Modify Knowledge Base Type Tag Name
     * Updates the name of an existing tag.
     *
     * @param updateKnowledgeTagRequest (optional)
     * @return Call&lt;Tag&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @PATCH("datasets/tags")
    Call<Tag> updateKnowledgeTag_0(
        @Body UpdateKnowledgeTagRequest updateKnowledgeTagRequest
    );

}
