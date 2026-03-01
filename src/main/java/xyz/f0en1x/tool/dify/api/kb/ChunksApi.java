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
import xyz.f0en1x.tool.dify.model.kb.chunk.ChildChunkListResponse;
import xyz.f0en1x.tool.dify.model.kb.chunk.ChildChunkResponse;
import xyz.f0en1x.tool.dify.model.kb.chunk.CreateChildChunkRequest;
import xyz.f0en1x.tool.dify.model.kb.chunk.CreateSegmentsRequest;
import xyz.f0en1x.tool.dify.model.kb.chunk.SegmentDetailResponse;
import xyz.f0en1x.tool.dify.model.kb.chunk.SegmentListResponse;
import xyz.f0en1x.tool.dify.model.kb.chunk.SegmentPaginatedResponse;
import xyz.f0en1x.tool.dify.model.kb.chunk.UpdateChildChunkRequest;
import xyz.f0en1x.tool.dify.model.kb.chunk.UpdateSegmentRequest;

import java.util.UUID;

public interface ChunksApi {
    /**
     * Create Child Chunk
     * Creates a new child chunk under a parent segment in a document using the hierarchical mode.
     *
     * @param datasetId               The ID of the knowledge base. (required)
     * @param documentId              The ID of the document. (required)
     * @param segmentId               The ID of the parent segment. (required)
     * @param createChildChunkRequest (optional)
     * @return Call&lt;ChildChunkResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}/child_chunks")
    Call<ChildChunkResponse> createChildChunk(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId,
        @Body CreateChildChunkRequest createChildChunkRequest
    );

    /**
     * Create Child Chunk
     * Creates a new child chunk under a parent segment in a document using the hierarchical mode.
     *
     * @param datasetId               The ID of the knowledge base. (required)
     * @param documentId              The ID of the document. (required)
     * @param segmentId               The ID of the parent segment. (required)
     * @param createChildChunkRequest (optional)
     * @return Call&lt;ChildChunkResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}/child_chunks")
    Call<ChildChunkResponse> createChildChunk_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId,
        @Body CreateChildChunkRequest createChildChunkRequest
    );

    /**
     * Add Chunks to a Document
     * Adds one or more new chunks (segments) to a specific document. This is useful for manually adding curated content.
     *
     * @param datasetId             The ID of the knowledge base. (required)
     * @param documentId            The ID of the document. (required)
     * @param createSegmentsRequest (optional)
     * @return Call&lt;SegmentListResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/documents/{document_id}/segments")
    Call<SegmentListResponse> createSegments(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId,
        @Body CreateSegmentsRequest createSegmentsRequest
    );

    /**
     * Add Chunks to a Document
     * Adds one or more new chunks (segments) to a specific document. This is useful for manually adding curated content.
     *
     * @param datasetId             The ID of the knowledge base. (required)
     * @param documentId            The ID of the document. (required)
     * @param createSegmentsRequest (optional)
     * @return Call&lt;SegmentListResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/documents/{document_id}/segments")
    Call<SegmentListResponse> createSegments_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId,
        @Body CreateSegmentsRequest createSegmentsRequest
    );

    /**
     * Delete Child Chunk
     * Deletes a specific child chunk.
     *
     * @param datasetId    The ID of the knowledge base. (required)
     * @param documentId   The ID of the document. (required)
     * @param segmentId    The ID of the parent segment. (required)
     * @param childChunkId The ID of the child chunk to delete. (required)
     * @return Call&lt;Void&gt;
     */
    @DELETE("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}/child_chunks/{child_chunk_id}")
    Call<Void> deleteChildChunk(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId,
        @Path("child_chunk_id") UUID childChunkId
    );

    /**
     * Delete Child Chunk
     * Deletes a specific child chunk.
     *
     * @param datasetId    The ID of the knowledge base. (required)
     * @param documentId   The ID of the document. (required)
     * @param segmentId    The ID of the parent segment. (required)
     * @param childChunkId The ID of the child chunk to delete. (required)
     * @return Call&lt;Void&gt;
     */
    @DELETE("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}/child_chunks/{child_chunk_id}")
    Call<Void> deleteChildChunk_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId,
        @Path("child_chunk_id") UUID childChunkId
    );

    /**
     * Delete a Chunk in a Document
     * Deletes a specific chunk (segment) from a document.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document. (required)
     * @param segmentId  The ID of the segment to delete. (required)
     * @return Call&lt;Void&gt;
     */
    @DELETE("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}")
    Call<Void> deleteSegment(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId
    );

    /**
     * Delete a Chunk in a Document
     * Deletes a specific chunk (segment) from a document.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document. (required)
     * @param segmentId  The ID of the segment to delete. (required)
     * @return Call&lt;Void&gt;
     */
    @DELETE("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}")
    Call<Void> deleteSegment_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId
    );

    /**
     * Get Child Chunks
     * Retrieves a list of child chunks for a specific parent segment.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document. (required)
     * @param segmentId  The ID of the parent segment. (required)
     * @param keyword    Search keyword to filter child chunks. (optional)
     * @param page       Page number for pagination. (optional, default to 1)
     * @param limit      Number of items to return per page. (optional, default to 20)
     * @return Call&lt;ChildChunkListResponse&gt;
     */
    @GET("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}/child_chunks")
    Call<ChildChunkListResponse> getChildChunks(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId,
        @Query("keyword") String keyword, @Query("page") Integer page, @Query("limit") Integer limit
    );

    /**
     * Get Child Chunks
     * Retrieves a list of child chunks for a specific parent segment.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document. (required)
     * @param segmentId  The ID of the parent segment. (required)
     * @param keyword    Search keyword to filter child chunks. (optional)
     * @param page       Page number for pagination. (optional, default to 1)
     * @param limit      Number of items to return per page. (optional, default to 20)
     * @return Call&lt;ChildChunkListResponse&gt;
     */
    @GET("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}/child_chunks")
    Call<ChildChunkListResponse> getChildChunks_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId,
        @Query("keyword") String keyword, @Query("page") Integer page, @Query("limit") Integer limit
    );

    /**
     * Get a Chunk Details in a Document
     * Retrieves the details of a specific chunk (segment) within a document.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document. (required)
     * @param segmentId  The ID of the segment. (required)
     * @return Call&lt;SegmentDetailResponse&gt;
     */
    @GET("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}")
    Call<SegmentDetailResponse> getSegmentDetail(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId
    );

    /**
     * Get a Chunk Details in a Document
     * Retrieves the details of a specific chunk (segment) within a document.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document. (required)
     * @param segmentId  The ID of the segment. (required)
     * @return Call&lt;SegmentDetailResponse&gt;
     */
    @GET("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}")
    Call<SegmentDetailResponse> getSegmentDetail_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId
    );

    /**
     * Get Chunks from a Document
     * Retrieves a paginated list of chunks (segments) from a specific document.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document. (required)
     * @param keyword    Keyword to filter segments by content. (optional)
     * @param status     Filter segments by their indexing status. (optional)
     * @param page       Page number for pagination. (optional, default to 1)
     * @param limit      Number of items to return per page. (optional, default to 20)
     * @return Call&lt;SegmentPaginatedResponse&gt;
     */
    @GET("datasets/{dataset_id}/documents/{document_id}/segments")
    Call<SegmentPaginatedResponse> listSegments(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Query("keyword") String keyword,
        @Query("status") String status, @Query("page") Integer page, @Query("limit") Integer limit
    );

    /**
     * Get Chunks from a Document
     * Retrieves a paginated list of chunks (segments) from a specific document.
     *
     * @param datasetId  The ID of the knowledge base. (required)
     * @param documentId The ID of the document. (required)
     * @param keyword    Keyword to filter segments by content. (optional)
     * @param status     Filter segments by their indexing status. (optional)
     * @param page       Page number for pagination. (optional, default to 1)
     * @param limit      Number of items to return per page. (optional, default to 20)
     * @return Call&lt;SegmentPaginatedResponse&gt;
     */
    @GET("datasets/{dataset_id}/documents/{document_id}/segments")
    Call<SegmentPaginatedResponse> listSegments_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Query("keyword") String keyword,
        @Query("status") String status, @Query("page") Integer page, @Query("limit") Integer limit
    );

    /**
     * Update Child Chunk
     * Updates the content of a specific child chunk.
     *
     * @param datasetId               The ID of the knowledge base. (required)
     * @param documentId              The ID of the document. (required)
     * @param segmentId               The ID of the parent segment. (required)
     * @param childChunkId            The ID of the child chunk to update. (required)
     * @param updateChildChunkRequest (optional)
     * @return Call&lt;ChildChunkResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @PATCH("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}/child_chunks/{child_chunk_id}")
    Call<ChildChunkResponse> updateChildChunk(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId,
        @Path("child_chunk_id") UUID childChunkId, @Body UpdateChildChunkRequest updateChildChunkRequest
    );

    /**
     * Update Child Chunk
     * Updates the content of a specific child chunk.
     *
     * @param datasetId               The ID of the knowledge base. (required)
     * @param documentId              The ID of the document. (required)
     * @param segmentId               The ID of the parent segment. (required)
     * @param childChunkId            The ID of the child chunk to update. (required)
     * @param updateChildChunkRequest (optional)
     * @return Call&lt;ChildChunkResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @PATCH("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}/child_chunks/{child_chunk_id}")
    Call<ChildChunkResponse> updateChildChunk_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId,
        @Path("child_chunk_id") UUID childChunkId, @Body UpdateChildChunkRequest updateChildChunkRequest
    );

    /**
     * Update a Chunk in a Document
     * Updates the content, keywords, or status of a specific chunk (segment).
     *
     * @param datasetId            The ID of the knowledge base. (required)
     * @param documentId           The ID of the document. (required)
     * @param segmentId            The ID of the segment to update. (required)
     * @param updateSegmentRequest (optional)
     * @return Call&lt;SegmentDetailResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}")
    Call<SegmentDetailResponse> updateSegment(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId,
        @Body UpdateSegmentRequest updateSegmentRequest
    );

    /**
     * Update a Chunk in a Document
     * Updates the content, keywords, or status of a specific chunk (segment).
     *
     * @param datasetId            The ID of the knowledge base. (required)
     * @param documentId           The ID of the document. (required)
     * @param segmentId            The ID of the segment to update. (required)
     * @param updateSegmentRequest (optional)
     * @return Call&lt;SegmentDetailResponse&gt;
     */
    @Headers({
        "Content-Type:application/json"
    })
    @POST("datasets/{dataset_id}/documents/{document_id}/segments/{segment_id}")
    Call<SegmentDetailResponse> updateSegment_0(
        @Path("dataset_id") UUID datasetId, @Path("document_id") UUID documentId, @Path("segment_id") UUID segmentId,
        @Body UpdateSegmentRequest updateSegmentRequest
    );

}
