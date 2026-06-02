package hello.item_service.domain.item.mapper;

import hello.item_service.domain.item.Item;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ItemMapper {
    void save(Item item);

    Item findById(Long id);

    List<Item> findAll();

    void update(
            @Param("itemId") Long itemId,
            @Param("updateParam") Item updateParam
    );

    void clearStore();
}