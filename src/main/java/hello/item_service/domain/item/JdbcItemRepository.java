package hello.item_service.domain.item;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
@RequiredArgsConstructor
@Primary
public class JdbcItemRepository implements ItemRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public Item save(Item item) {

        String sql =
                "insert into items(item_name, price, quantity) values (?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {

            PreparedStatement ps =
                    con.prepareStatement(sql, new String[]{"id"});

            ps.setString(1, item.getItemName());
            ps.setInt(2, item.getPrice());
            ps.setInt(3, item.getQuantity());

            return ps;

        }, keyHolder);

        item.setId(keyHolder.getKey().longValue());

        return item;
    }

    @Override
    public Item findById(Long id) {

        String sql =
                "select * from items where id = ?";

        return jdbcTemplate.queryForObject(
                sql,
                itemRowMapper(),
                id
        );
    }

    @Override
    public List<Item> findAll() {

        String sql =
                "select * from items";

        return jdbcTemplate.query(
                sql,
                itemRowMapper()
        );
    }

    @Override
    public void update(Long itemId, Item updateParam) {

        String sql =
                """
                update items
                   set item_name = ?,
                       price = ?,
                       quantity = ?
                 where id = ?
                """;

        jdbcTemplate.update(
                sql,
                updateParam.getItemName(),
                updateParam.getPrice(),
                updateParam.getQuantity(),
                itemId
        );
    }

    private RowMapper<Item> itemRowMapper() {

        return (rs, rowNum) -> {

            Item item = new Item();

            item.setId(rs.getLong("id"));
            item.setItemName(rs.getString("item_name"));
            item.setPrice(rs.getInt("price"));
            item.setQuantity(rs.getInt("quantity"));

            return item;
        };
    }

    @Override
    public void clearStore() {
        jdbcTemplate.update("truncate table items");
    }
}
