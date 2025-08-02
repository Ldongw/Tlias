package don.pojo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Student {
    private Integer id;              // id number非必须id
    private String name;             // name string非必须姓名
    private String no;               // no string非必须学号
    private Integer gender;          // gender number非必须性别(1: 男 , 2: 女)
    private String phone;            // phone string非必须手机号
    private Integer degree;          // degree number非必须学历(1:初中,2:高中,3:大专,4:本科,5:硕士,6:博士)
    private Integer score;           // 分数
    private String idCard;           // idCard string非必须身份证号
    private Integer isCollege;       // isCollege number非必须是否是院校学生 (1: 是, 0: 否)
    private String address;          // address string非必须联系地址
    private LocalDate graduationDate;   // graduationDate string非必须毕业时间
    private Integer violationCount;  // violationCount number非必须违纪次数
    private Integer violationScore;  // violationScore number非必须违纪扣分
    private Integer clazzId;         // clazzId number非必须班级ID
    private String clazzName;        // clazzName string非必须班级名称
    private LocalDateTime createTime;       // createTime string非必须创建时间
    private LocalDateTime updateTime;   // updateTime string非必须更新时间
}
