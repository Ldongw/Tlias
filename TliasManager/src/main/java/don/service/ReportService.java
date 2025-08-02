package don.service;

import don.pojo.ClazzOption;
import don.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {

    JobOption getEmpJobData();

    List<Map<String,Object>> getEmpGenderData();

    List<Map<String,Object>> getStudentDegreeData();

    ClazzOption getStudentCountData();
}
