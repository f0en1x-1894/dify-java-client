package xyz.f0en1x.tool.dify.api.kb;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import xyz.f0en1x.tool.dify.model.kb.dataset.CreateDatasetRequest;
import xyz.f0en1x.tool.dify.model.kb.dataset.Dataset;
import xyz.f0en1x.tool.dify.model.kb.dataset.DatasetDetail;
import xyz.f0en1x.tool.dify.model.kb.dataset.DatasetListResponse;
import xyz.f0en1x.tool.dify.model.kb.dataset.UpdateDatasetRequest;
import xyz.f0en1x.tool.dify.model.kb.model.RetrieveRequest;
import xyz.f0en1x.tool.dify.model.kb.model.RetrieveResponse;

import java.util.List;
import java.util.UUID;

public interface DatasetsApi {
    /**
     * Create an Empty Knowledge Base
     * Creates a new, empty knowledge base (dataset) with specified configurations.
     *
     * @param createDatasetRequest (optional)
     * @return Call&lt;Dataset&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets")
    Call<Dataset> createDataset(
        @Body CreateDatasetRequest createDatasetRequest
    );

    /**
     * Create an Empty Knowledge Base
     * Creates a new, empty knowledge base (dataset) with specified configurations.
     *
     * @param createDatasetRequest (optional)
     * @return Call&lt;Dataset&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets")
    Call<Dataset> createDataset_0(
        @Body CreateDatasetRequest createDatasetRequest
    );

    /**
     * Delete a Knowledge Base
     * Deletes a knowledge base and all its associated documents and data.
     *
     * @param datasetId The unique identifier of the knowledge base to delete. (required)
     * @return Call&lt;Void&gt;
     */
    @DELETE("datasets/{dataset_id}")
    Call<Void> deleteDataset(
        @Path("dataset_id") UUID datasetId
    );

    /**
     * Delete a Knowledge Base
     * Deletes a knowledge base and all its associated documents and data.
     *
     * @param datasetId The unique identifier of the knowledge base to delete. (required)
     * @return Call&lt;Void&gt;
     */
    @DELETE("datasets/{dataset_id}")
    Call<Void> deleteDataset_0(
        @Path("dataset_id") UUID datasetId
    );

    /**
     * Get Knowledge Base Details
     * Fetches the detailed information of a specific knowledge base by its ID.
     *
     * @param datasetId The unique identifier of the knowledge base. (required)
     * @return Call&lt;DatasetDetail&gt;
     */
    @GET("datasets/{dataset_id}")
    Call<DatasetDetail> getDatasetDetail(
        @Path("dataset_id") UUID datasetId
    );

    /**
     * Get Knowledge Base Details
     * Fetches the detailed information of a specific knowledge base by its ID.
     *
     * @param datasetId The unique identifier of the knowledge base. (required)
     * @return Call&lt;DatasetDetail&gt;
     */
    @GET("datasets/{dataset_id}")
    Call<DatasetDetail> getDatasetDetail_0(
        @Path("dataset_id") UUID datasetId
    );

    /**
     * Get Knowledge Base List
     * Retrieves a list of knowledge bases, with options for pagination and filtering.
     *
     * @param keyword    Search keyword to filter datasets by name. (optional)
     * @param tagIds     List of tag IDs to filter by. Datasets must have all specified tags. (optional)
     * @param page       Page number for pagination. (optional, default to 1)
     * @param limit      Number of items to return per page. (optional, default to 20)
     * @param includeAll Whether to include all datasets. This is effective only for workspace owners. (optional, default to false)
     * @return Call&lt;DatasetListResponse&gt;
     */
    @GET("datasets")
    Call<DatasetListResponse> listDatasets(
        @Query("keyword") String keyword, @Query("tag_ids") List<String> tagIds, @Query("page") Integer page,
        @Query("limit") Integer limit, @Query("include_all") Boolean includeAll
    );

    /**
     * Get Knowledge Base List
     * Retrieves a list of knowledge bases, with options for pagination and filtering.
     *
     * @param keyword    Search keyword to filter datasets by name. (optional)
     * @param tagIds     List of tag IDs to filter by. Datasets must have all specified tags. (optional)
     * @param page       Page number for pagination. (optional, default to 1)
     * @param limit      Number of items to return per page. (optional, default to 20)
     * @param includeAll Whether to include all datasets. This is effective only for workspace owners. (optional, default to false)
     * @return Call&lt;DatasetListResponse&gt;
     */
    @GET("datasets")
    Call<DatasetListResponse> listDatasets_0(
        @Query("keyword") String keyword, @Query("tag_ids") List<String> tagIds, @Query("page") Integer page,
        @Query("limit") Integer limit, @Query("include_all") Boolean includeAll
    );

    /**
     * Retrieve Chunks from a Knowledge Base / Test Retrieval
     * Performs a search query against a knowledge base to retrieve the most relevant chunks (segments). This endpoint can be used for both production retrieval and test retrieval.
     *
     * @param datasetId       The ID of the knowledge base to retrieve from. (required)
     * @param retrieveRequest (optional)
     * @return Call&lt;RetrieveResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/retrieve")
    Call<RetrieveResponse> retrieveSegments(
        @Path("dataset_id") UUID datasetId, @Body RetrieveRequest retrieveRequest
    );

    /**
     * Retrieve Chunks from a Knowledge Base / Test Retrieval
     * Performs a search query against a knowledge base to retrieve the most relevant chunks (segments). This endpoint can be used for both production retrieval and test retrieval.
     *
     * @param datasetId       The ID of the knowledge base to retrieve from. (required)
     * @param retrieveRequest (optional)
     * @return Call&lt;RetrieveResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/retrieve")
    Call<RetrieveResponse> retrieveSegments_0(
        @Path("dataset_id") UUID datasetId, @Body RetrieveRequest retrieveRequest
    );

    /**
     * Update Knowledge Base
     * Updates the settings of a specific knowledge base.
     *
     * @param datasetId            The unique identifier of the knowledge base. (required)
     * @param updateDatasetRequest (optional)
     * @return Call&lt;DatasetDetail&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @PATCH("datasets/{dataset_id}")
    Call<DatasetDetail> updateDataset(
        @Path("dataset_id") UUID datasetId, @Body UpdateDatasetRequest updateDatasetRequest
    );

    /**
     * Update Knowledge Base
     * Updates the settings of a specific knowledge base.
     *
     * @param datasetId            The unique identifier of the knowledge base. (required)
     * @param updateDatasetRequest (optional)
     * @return Call&lt;DatasetDetail&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @PATCH("datasets/{dataset_id}")
    Call<DatasetDetail> updateDataset_0(
        @Path("dataset_id") UUID datasetId, @Body UpdateDatasetRequest updateDatasetRequest
    );

}
