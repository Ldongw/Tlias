package don.mapper;

import don.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper {

    void insertBatch(List<EmpExpr> exprList);

    void deleteByEmpIds(Integer[] empIds);

    List<EmpExpr> getInfoById(Integer id);
}
