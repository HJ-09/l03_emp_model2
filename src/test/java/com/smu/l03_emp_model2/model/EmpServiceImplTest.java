package com.smu.l03_emp_model2.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EmpServiceImplTest {

    private static EmpService empService;
    @BeforeAll
    static void init() throws Exception {
        empService=new EmpServiceImpl(DBFactory.getConn());
    }

    @Test
    void register() throws Exception {
        EmpDto emp=new EmpDto();
        emp.setEmpno(9408);
        emp.setEname("윤하22");
        //emp.setMgr(1234); //없는 mgr 써볼게 ~ ~ 오류가 뜨면 성공 ^0^ ⇒ 오류 뜸 성공~~
        emp.setMgr(7900);
        emp.setDeptno(30);
        emp.setComm(0.0);
        emp.setSal(2800.0);
        emp.setJob("STester");
        emp.setHiredate(java.sql.Date.valueOf("2007-03-15"));

        //실행레츠고
        empService.register(emp);
        boolean excute=empService.register(emp);
        Assertions.assertTrue(excute);
    }

    @Test
    void modify() throws Exception {
        //오류부터 테스트 하세욜
        EmpDto emp=new EmpDto();
        emp.setEmpno(9408);
        emp.setEname("있는지");
        emp.setMgr(null);
        emp.setDeptno(20);
        emp.setComm(50.0);
        emp.setSal(2800.0);
        emp.setJob("BTester");
        emp.setHiredate(java.sql.Date.valueOf("2010-08-15"));

        boolean result=empService.modify(emp);
        assertTrue(result); //import에 Assertions 잇어서 생략해도 댐.
        System.out.println(empService.readById(emp.getEmpno()));

    }

    @Test
    void remove() throws Exception {
        boolean result=empService.remove(1111);
        assertTrue(result);
    }
}