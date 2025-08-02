package don.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClazzQueryParam {
    private Integer page = 1;
    private Integer pageSize = 10;
    private String name;//课程名
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;//开课
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;//结课
}
