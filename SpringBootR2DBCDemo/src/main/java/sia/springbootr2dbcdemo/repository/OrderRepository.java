package sia.springbootr2dbcdemo.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import sia.springbootr2dbcdemo.domain.TacoOrder;

public interface OrderRepository extends ReactiveCrudRepository<TacoOrder,Long> {

}
