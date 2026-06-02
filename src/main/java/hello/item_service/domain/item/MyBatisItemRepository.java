package hello.item_service.domain.item;

import hello.item_service.domain.item.mapper.ItemMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
@Primary
public class MyBatisItemRepository implements ItemRepository {

    private final ItemMapper itemMapper;

    @Override
    public Item save(Item item) {

        itemMapper.save(item);

        return item;
    }

    @Override
    public Item findById(Long id) {

        return itemMapper.findById(id);
    }

    @Override
    public List<Item> findAll() {

        return itemMapper.findAll();
    }

    @Override
    public void update(Long itemId, Item updateParam) {

        itemMapper.update(itemId, updateParam);
    }

    @Override
    public void clearStore() {

        itemMapper.clearStore();
    }
}