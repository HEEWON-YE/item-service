package hello.item_service.web.item.basic;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.sql.DataSource;
import java.sql.Connection;

@Controller
@RequiredArgsConstructor
public class TestController {

    private final DataSource dataSource;

    @GetMapping("/test")
    @ResponseBody
    public String test() throws Exception {

        Connection con = dataSource.getConnection();

        return con.getMetaData().getURL();
    }
}