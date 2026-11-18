package document;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.elasticsearch.annotations.DateFormat;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.time.LocalDateTime;
import java.util.List;

@Document(indexName = "posts")
@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PostDocument {
 @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Field(type = FieldType.Text)
    private String title;
    @Field(type = FieldType.Text)
    private String context;
    @Field(type = FieldType.Keyword)
    private String author;
    @Field(type = FieldType.Keyword)
    private List<String> tags;
    @Field(type = FieldType.Date, format = DateFormat.date_hour_minute_second_millis )
    private LocalDateTime creationAt;
}
