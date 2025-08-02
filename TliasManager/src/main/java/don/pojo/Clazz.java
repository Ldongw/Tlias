package don.pojo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Clazz {
    private Integer id;
    private String name;//班级名称
    private String room;//班级教室
    private LocalDate beginDate;//开课时间
    private LocalDate endDate;//结课时间
    private Integer masterId;//班主任（员工ID)
    private String masterName;//班主任姓名(员工姓名）
    private Integer subject;//学科, 1:java, 2:前端, 3:大数据, 4:Python, 5:Go, 6:嵌入式
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String status;//状态：未开班，已开班，已结课
}
