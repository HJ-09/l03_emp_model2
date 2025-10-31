package com.smu.l03_emp_model2.model;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;


//참고로 @Test 함수는 순서가 없음 ~ ~ ~ ~ ~ 정해조야해!

class EmpDaoImplTest {

    private static EmpDao empDao=null; //테스트함수에 해당 필드를 사용불가 static으로 고유자원등록 레츠고
    //└─ static? ⇒ 실행될 때 한 번 만들어지는 것
    @BeforeAll //밑에 테스트들 실행되기 전에 얘가 먼저 실행이 됨.
    static void init() throws Exception {
        empDao=new EmpDaoImpl(DBFactory.getConn());
    }


    @Test
    void findAllOrderEmpno() throws Exception {
        //EmpDao empDao=new EmpDaoImpl(DBFactory.getConn()); //BeforeAll 테스트 만들어둬서 필요업음.
        System.out.println(empDao.findAllOrderEmpno());
    }

    @Test
    void findById() throws Exception {
//        EmpDao empDao=new EmpDaoImpl(DBFactory.getConn());  //BeforeAll 테스트 만들어둬서 필요업음.
        System.out.println(empDao.findById(5555));
    }

    @Test
    void insert() throws Exception {
        EmpDto emp=new EmpDto();
        emp.setEmpno(2133);
        emp.setEname("포도씨");
        emp.setJob("tester");
        emp.setDeptno(10);
        emp.setMgr(7900);
        emp.setSal(550.55);
        emp.setComm(55.55);
        emp.setHiredate(java.sql.Date.valueOf("2025-06-05"));
//        EmpDao empDao=new EmpDaoImpl(DBFactory.getConn()); //BeforeAll 테스트 만들어둬서 필요업음.
        //System.out.println(empDao.insert(emp));
        int insert = empDao.insert(emp);
        System.out.println(insert);

        //┌─ 조건 레츠고
        Assertions.assertEquals(1,insert); //오류가 뜨지 않고 결과가 1일 때만 테스트 성공
        EmpDto insertEmp=empDao.findById(emp.getEmpno());
        System.out.println(insertEmp);

    }

    @Test
    void update() throws Exception { //try-catch말고 throws Exception 해야지 오류가 떴을 때 실행 x
        EmpDto emp=new EmpDto();
        emp.setEmpno(2131);
        emp.setEname("수정고");
        emp.setJob("Ntest");
        emp.setDeptno(20);
        emp.setMgr(7900);
        emp.setSal(3000.0);
        emp.setComm(55.55);
        emp.setHiredate(java.sql.Date.valueOf("2024-03-04"));

        int excute=empDao.update(emp);
        Assertions.assertEquals(1,excute); //0이 뜰 때는, 내가 수정하려는 레코드를 누가 삭제했을 때..! 띄용. 0이 뜬게 오류는 아님.
        //┌─ 수정됐는지 볼게 ~
        System.out.println(empDao.findById(emp.getEmpno()));
    }

    @Test
    //@AfterAll //순서 정해줄게. 전체 실행 시에 맨 마지막에 삭제 부탁~
    //└─ 근데 단위테스트에는 맞지 않으니까 안 할게~
    void delete() throws Exception { //Test는 static 없어도 되는데 AfterAll은 static 필요할게!
        int excute=empDao.delete(2133);
        Assertions.assertEquals(1,excute); //쓸 필요 없는데 상징적으로 그냥~
    }

    @Test
    void updateMgrSetNullByMgr() throws Exception {
        System.out.println(empDao.findById(2133)); //mgr이 null 되기 전을 출력
        int empno=7900; //7900이 퇴사한대! 그래서 이 사번을 참조하는 사원을 찾아서 mgr에서 7900을 null로 바꿀게~
        int excute=empDao.updateMgrSetNullByMgr(empno);
        Assertions.assertTrue(excute>0); //상사는 복수가 참조할 수 있어서 "">0""
        //=== Assertions.assertEquals(1,excute);
        System.out.println(empDao.findById(2133)); //mgr이 null 되고나서 출력
    }
}