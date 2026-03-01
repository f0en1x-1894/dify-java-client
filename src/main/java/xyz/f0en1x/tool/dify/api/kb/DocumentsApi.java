package xyz.f0en1x.tool.dify.api.kb;

import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Multipart;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;
import xyz.f0en1x.tool.dify.model.kb.document.BatchUpdateDocumentStatus200Response;
import xyz.f0en1x.tool.dify.model.kb.document.BatchUpdateDocumentStatusRequest;
import xyz.f0en1x.tool.dify.model.kb.document.CreateDocumentByTextRequest;
import xyz.f0en1x.tool.dify.model.kb.document.DocumentCreationResponse;
import xyz.f0en1x.tool.dify.model.kb.document.DocumentDetail;
import xyz.f0en1x.tool.dify.model.kb.document.DocumentListResponse;
import xyz.f0en1x.tool.dify.model.kb.document.GetDocumentIndexingStatus200Response;
import xyz.f0en1x.tool.dify.model.kb.document.UpdateDocumentByTextRequest;

import java.util.UUID;

public interface DocumentsApi {
    /**
     * Update Document Status
     * Performs a batch action to update the status of one or more documents (e.g., enable, disable, archive).
     *
     * @param datasetId                        The ID of the knowledge base. (required)
     * @param action                           The action to perform on the documents. (required)
     * @param batchUpdateDocumentStatusRequest (optional)
     * @return Call&lt;BatchUpdateDocumentStatus200Response&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @PATCH("datasets/{dataset_id}/documents/status/{action}")
    Call<BatchUpdateDocumentStatus200Response> batchUpdateDocumentStatus(
        @Path("dataset_id") UUID datasetId, @Path("action") String action,
        @Body BatchUpdateDocumentStatusRequest batchUpdateDocumentStatusRequest
    );

    /**
     * Update Document Status
     * Performs a batch action to update the status of one or more documents (e.g., enable, disable, archive).
     *
     * @param datasetId                        The ID of the knowledge base. (required)
     * @param action                           The action to perform on the documents. (required)
     * @param batchUpdateDocumentStatusRequest (optional)
     * @return Call&lt;BatchUpdateDocumentStatus200Response&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @PATCH("datasets/{dataset_id}/documents/status/{action}")
    Call<BatchUpdateDocumentStatus200Response> batchUpdateDocumentStatus_0(
        @Path("dataset_id") UUID datasetId, @Path("action") String action,
        @Body BatchUpdateDocumentStatusRequest batchUpdateDocumentStatusRequest
    );

    /**
     * Create a Document from a File
     * Creates a new document within an existing knowledge base by uploading a file.
     *
     * @param datasetId The ID of the knowledge base to add the document to. (required)
     * @param data      A JSON string containing document metadata and processing rules. See &#x60;CreateDocumentByFileRequestData&#x60; schema for details. (optional)
     * @param _file     The file to upload. (optional)
     * @return Call&lt;DocumentCreationResponse&gt;
     */
    @Multipart
    @POST("datasets/{dataset_id}/document/create-by-file")
    Call<DocumentCreationResponse> createDocumentFromFile(
        @Path("dataset_id") UUID datasetId, @Part("data") String data, @Part MultipartBody.Part _file
    );

    /**
     * Create a Document from a File
     * Creates a new document within an existing knowledge base by uploading a file.
     *
     * @param datasetId The ID of the knowledge base to add the document to. (required)
     * @param data      A JSON string containing document metadata and processing rules. See &#x60;CreateDocumentByFileRequestData&#x60; schema for details. (optional)
     * @param _file     The file to upload. (optional)
     * @return Call&lt;DocumentCreationResponse&gt;
     */
    @Multipart
    @POST("datasets/{dataset_id}/document/create-by-file")
    Call<DocumentCreationResponse> createDocumentFromFile_0(
        @Path("dataset_id") UUID datasetId, @Part("data") String data, @Part MultipartBody.Part _file
    );

    /**
     * Create a Document from Text
     * Creates a new document within an existing knowledge base directly from text content.
     *
     * @param datasetId                   The ID of the knowledge base to add the document to. (required)
     * @param createDocumentByTextRequest (optional)
     * @return Call&lt;DocumentCreationResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/document/create-by-text")
    Call<DocumentCreationResponse> createDocumentFromText(
        @Path("dataset_id") UUID datasetId, @Body CreateDocumentByTextRequest createDocumentByTextRequest
    );

    /**
     * Create a Document from Text
     * Creates a new document within an existing knowledge base directly from text content.
     *
     * @param datasetId                   The ID of the knowledge base to add the document to. (required)
     * @param createDocumentByTextRequest (optional)
     * @return Call&lt;DocumentCreationResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/document/create-by-text")
    Call<DocumentCreationResponse> createDocumentFromText_0(
        @Path("dataset_id") UUID datasetId, @Body CreateDocumentByTextRequest createDocumentByTextRequest
    );

    /**
     * Delete a Document
     * Deletes a specific document from a knowledge base.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document to delete. (required)
     * @return Call&lt;Void&gt;
     */
    @DELETE("datasets/{dataset_id}/documents/{document_id}")
    Call<Void> deleteDocument(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId
    );

    /**
     * Delete a Document
     * Deletes a specific document from a knowledge base.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document to delete. (required)
     * @return Call&lt;Void&gt;
     */
    @DELETE("datasets/{dataset_id}/documents/{document_id}")
    Call<Void> deleteDocument_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId
    );

    /**
     * Get Document Detail
     * Retrieves detailed information about a single document, including its processing rules and status.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document. (required)
     * @param metadata   Metadata filter: &#x60;all&#x60; returns all metadata, &#x60;only&#x60; returns only custom metadata, &#x60;without&#x60; returns no metadata. (optional, default to all)
     * @return Call&lt;DocumentDetail&gt;
     */
    @GET("datasets/{dataset_id}/documents/{document_id}")
    Call<DocumentDetail> getDocumentDetail(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Query("metadata") String metadata
    );

    /**
     * Get Document Detail
     * Retrieves detailed information about a single document, including its processing rules and status.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document. (required)
     * @param metadata   Metadata filter: &#x60;all&#x60; returns all metadata, &#x60;only&#x60; returns only custom metadata, &#x60;without&#x60; returns no metadata. (optional, default to all)
     * @return Call&lt;DocumentDetail&gt;
     */
    @GET("datasets/{dataset_id}/documents/{document_id}")
    Call<DocumentDetail> getDocumentDetail_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Query("metadata") String metadata
    );

    /**
     * Get Document Embedding Status (Progress)
     * Retrieves the indexing status for a batch of documents, showing the progress of embedding and processing.
     *
     * @param datasetId The ID of the knowledge base. (required)
     * @param batch     The batch number returned from the document creation endpoint. (required)
     * @return Call&lt;GetDocumentIndexingStatus200Response&gt;
     */
    @GET("datasets/{dataset_id}/documents/{batch}/indexing-status")
    Call<GetDocumentIndexingStatus200Response> getDocumentIndexingStatus(
        @Path("dataset_id") UUID datasetId, @Path("batch") String batch
    );

    /**
     * Get Document Embedding Status (Progress)
     * Retrieves the indexing status for a batch of documents, showing the progress of embedding and processing.
     *
     * @param datasetId The ID of the knowledge base. (required)
     * @param batch     The batch number returned from the document creation endpoint. (required)
     * @return Call&lt;GetDocumentIndexingStatus200Response&gt;
     */
    @GET("datasets/{dataset_id}/documents/{batch}/indexing-status")
    Call<GetDocumentIndexingStatus200Response> getDocumentIndexingStatus_0(
        @Path("dataset_id") UUID datasetId, @Path("batch") String batch
    );

    /**
     * Get the Document List of a Knowledge Base
     * Retrieves a paginated list of all documents within a specified knowledge base.
     *
     * @param datasetId The ID of the knowledge base. (required)
     * @param keyword   Keyword to search for in document names. (optional)
     * @param page      Page number for pagination. (optional, default to 1)
     * @param limit     Number of items to return per page. (optional, default to 20)
     * @return Call&lt;DocumentListResponse&gt;
     */
    @GET("datasets/{dataset_id}/documents")
    Call<DocumentListResponse> listDocuments(
        @Path("dataset_id") UUID datasetId, @Query("keyword") String keyword, @Query("page") Integer page,
        @Query("limit") Integer limit
    );

    /**
     * Get the Document List of a Knowledge Base
     * Retrieves a paginated list of all documents within a specified knowledge base.
     *
     * @param datasetId The ID of the knowledge base. (required)
     * @param keyword   Keyword to search for in document names. (optional)
     * @param page      Page number for pagination. (optional, default to 1)
     * @param limit     Number of items to return per page. (optional, default to 20)
     * @return Call&lt;DocumentListResponse&gt;
     */
    @GET("datasets/{dataset_id}/documents")
    Call<DocumentListResponse> listDocuments_0(
        @Path("dataset_id") UUID datasetId, @Query("keyword") String keyword, @Query("page") Integer page,
        @Query("limit") Integer limit
    );

    /**
     * Update a Document with a File
     * Updates an existing document by uploading a new file, replacing its content.
     *
     * @param datasetId  The ID of the knowledge base containing the document. (required)
     * @param documentId The ID of the document to update. (required)
     * @param data       A JSON string containing optional document name and processing rules. See &#x60;UpdateDocumentByFileRequestData&#x60; schema. (optional)
     * @param _file      The new file to upload. (optional)
     * @return Call&lt;DocumentCreationResponse&gt;
     */
    @Multipart
    @POST("datasets/{dataset_id}/documents/{document_id}/update-by-file")
    Call<DocumentCreationResponse> updateDocumentByFile(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Part("data") String data,
        @Part MultipartBody.Part _file
    );

    /**
     * Update a Document with a File
     * Updates an existing document by uploading a new file, replacing its content.
     *
     * @param datasetId  The ID of the knowledge base containing the document. (required)
     * @param documentId The ID of the document to update. (required)
     * @param data       A JSON string containing optional document name and processing rules. See &#x60;UpdateDocumentByFileRequestData&#x60; schema. (optional)
     * @param _file      The new file to upload. (optional)
     * @return Call&lt;DocumentCreationResponse&gt;
     */
    @Multipart
    @POST("datasets/{dataset_id}/documents/{document_id}/update-by-file")
    Call<DocumentCreationResponse> updateDocumentByFile_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Part("data") String data,
        @Part MultipartBody.Part _file
    );

    /**
     * Update a Document with Text
     * Updates an existing document&#39;s content or settings using text.
     *
     * @param datasetId                   The ID of the knowledge base containing the document. (required)
     * @param documentId                  The ID of the document to update. (required)
     * @param updateDocumentByTextRequest (optional)
     * @return Call&lt;DocumentCreationResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/documents/{document_id}/update-by-text")
    Call<DocumentCreationResponse> updateDocumentByText(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId,
        @Body UpdateDocumentByTextRequest updateDocumentByTextRequest
    );

    /**
     * Update a Document with Text
     * Updates an existing document&#39;s content or settings using text.
     *
     * @param datasetId                   The ID of the knowledge base containing the document. (required)
     * @param documentId                  The ID of the document to update. (required)
     * @param updateDocumentByTextRequest (optional)
     * @return Call&lt;DocumentCreationResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/documents/{document_id}/update-by-text")
    Call<DocumentCreationResponse> updateDocumentByText_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId,
        @Body UpdateDocumentByTextRequest updateDocumentByTextRequest
    );

}
