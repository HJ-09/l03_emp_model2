package com.smu.l03_emp_model2.model;

import java.util.List;

public interface EmpDao { //dao는 데이터베이스 쿼리를 ''실제로'' 실행하는 친구 ! !
    //select find
    List<EmpDto> findAllOrderEmpno() throws Exception;
    //연결이 헐거우면 재사용성이 높아진다. 뮤?
    EmpDto findById(int empno) throws Exception; //Id는 PK를 의미함.
    int insert(EmpDto emp) throws Exception; //매개변수 emp는 form에 있는 데이터겠죵
    int update(EmpDto emp) throws Exception; //매개변수 emp는 form에 있는 데이터겠죵
    int delete(int empno) throws Exception;
    int updateMgrSetNullByMgr(int empno) throws Exception; //해당사번을 상사로 하는 사원의 상사번호를 null로 만들게~ (상사를 삭제하기 전에 필요)
    // └─ 예를 들어, 7890을 상사로 두고 있는 사람들이 있음. 7890이 퇴사했는데 7890이 상사인 사람들 번호는 그대로 7890이니께 null로 바꾸는거여..~
}
