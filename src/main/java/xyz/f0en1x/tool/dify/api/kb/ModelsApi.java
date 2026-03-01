package xyz.f0en1x.tool.dify.api.kb;

import retrofit2.Call;
import retrofit2.http.GET;
import xyz.f0en1x.tool.dify.model.kb.model.GetAvailableEmbeddingModels200Response;

public interface ModelsApi {
    /**
     * Get available embedding models
     * Fetches a list of all available text embedding models that can be used for creating and querying knowledge bases.
     *
     * @return Call&lt;GetAvailableEmbeddingModels200Response&gt;
     */
    @GET("workspaces/current/models/model-types/text-embedding")
    Call<GetAvailableEmbeddingModels200Response> getAvailableEmbeddingModels();

    /**
     * Get available embedding models
     * Fetches a list of all available text embedding models that can be used for creating and querying knowledge bases.
     *
     * @return Call&lt;GetAvailableEmbeddingModels200Response&gt;
     */
    @GET("workspaces/current/models/model-types/text-embedding")
    Call<GetAvailableEmbeddingModels200Response> getAvailableEmbeddingModels_0();

}
