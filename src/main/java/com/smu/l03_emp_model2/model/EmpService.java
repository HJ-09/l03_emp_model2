package com.smu.l03_emp_model2.model;

import java.util.List;

//최종사용자 === Controller(=servlet)

public interface EmpService {

    List<EmpDto> readAll() throws Exception; //select *  필요
    EmpDto readById(int empno) throws Exception; //select By id
    boolean register(EmpDto emp) throws Exception; //등록 //insert, selectById, selectDeptById ⇒ Dao
    boolean modify(EmpDto emp) throws Exception; //수정 //update, selectById, selectDeptById ⇒ Dao
    boolean remove(int empno) throws Exception; //삭제 //delete, updateMgrNullByMgr

}
