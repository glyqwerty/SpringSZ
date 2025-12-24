package sia.springbootr2dbcdemo.domain;

import lombok.*;
import org.springframework.data.annotation.Id;

@Data
@NoArgsConstructor
@RequiredArgsConstructor
@EqualsAndHashCode(exclude="id")
public class Ingredient {
    @Id
    private  Integer id;
    private @NonNull String slug;
    private @NonNull String name;
    private @NonNull Type type;
    public static enum Type{
        WRAP,PROTEIN,VEGGIES,CHEESE,SAUCE
    }
}
