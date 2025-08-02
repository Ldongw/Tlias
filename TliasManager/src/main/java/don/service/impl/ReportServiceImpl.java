package don.service.impl;

import don.mapper.EmpMapper;
import don.mapper.StudentMapper;
import don.pojo.ClazzOption;
import don.pojo.JobOption;
import don.pojo.Student;
import don.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public JobOption getEmpJobData() {
        List<Map<String,Object>> list = empMapper.countEmpJobData();
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new JobOption(jobList, dataList);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenderData();
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        /*List<Map<String,Object>> list = studentMapper.countStudentDegreeData();
        List<Object> degreeList = list.stream().map(dataMap->dataMap.get("degree")).toList();
        List<Object> numList = list.stream().map(dataMap->dataMap.get("num")).toList();
        */
        return studentMapper.countStudentDegreeData();
    }

    @Override
    public ClazzOption getStudentCountData() {
        List<Map<String,Object>> list = studentMapper.countStudentCountData();
        List<Object> clazzList = list.stream().map(dataMap->dataMap.get("clazz")).toList();
        List<Object> numList = list.stream().map(dataMap->dataMap.get("num")).toList();

        return new ClazzOption(clazzList,numList);
    }
}
