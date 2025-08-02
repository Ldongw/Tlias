package don.pojo;

import lombok.Data;

@Data
public class StudentQueryParam {
    Integer page;
    Integer pageSize;
    Integer degree;
    Integer classId;
    String name;
}
