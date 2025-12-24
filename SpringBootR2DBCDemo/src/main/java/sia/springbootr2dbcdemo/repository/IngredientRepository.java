package sia.springbootr2dbcdemo.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;
import sia.springbootr2dbcdemo.domain.Ingredient;

public interface IngredientRepository extends ReactiveCrudRepository<Ingredient,Long> {
    Mono<Ingredient> findBySlug(String slug);
}
