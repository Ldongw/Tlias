package don.pojo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Emp {
    private Integer id; //ID,主键
    private String username;//用户名
    private String password; //密码
    private String name; //姓名
    private Integer gender; //性别, 1:男，2：女
    private String phone; //手机号
    private Integer job;//职位,1:班主
    private Integer salary; //崭资
    private String image; //头像
    private LocalDate entryDate; //入职时间
    private Integer deptId; //关联的部门
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String deptName;

    private List<EmpExpr> exprList;//工作经历
}
