package com.engineeringdigest.RestApi.repository;

import document.PostDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import java.util.List;

public interface PostSearchRepository extends ElasticsearchRepository<PostDocument, Integer> {
    List<PostDocument> findByTitle(String title);

    List<PostDocument> findByTitleOrContext(String title, String content);

    List<PostDocument> findByTagsContaining(String tag);
}
