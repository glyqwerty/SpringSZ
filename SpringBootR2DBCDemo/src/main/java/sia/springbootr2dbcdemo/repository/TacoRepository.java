package sia.springbootr2dbcdemo.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import sia.springbootr2dbcdemo.domain.Taco;

public interface TacoRepository extends ReactiveCrudRepository<Taco,Long> {

}
