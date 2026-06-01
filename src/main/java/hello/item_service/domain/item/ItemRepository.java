package hello.item_service.domain.item;

import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ItemRepository {

    Item save(Item item);

    Item findById(Long id);

    List<Item> findAll();

    void update(Long itemId, Item updateParam);

    void clearStore();
}