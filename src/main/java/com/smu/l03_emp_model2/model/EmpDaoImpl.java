package com.smu.l03_emp_model2.model;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class EmpDaoImpl implements EmpDao {
    //밑에 메서드들 구현하려면 DB 접속 객체 필요 !!!!
    private final Connection conn;

    //└─ 필드에 final을 붙이는 2가지 이유.
    //① 절대 바뀌지 않을 것 같아서
    //② 생성자 정의를 ''강제''하기 위해서
    //→ 상수는 무조건 객체가 있어야 함. 근데 지금 EmpDaoImpl이 객체가 아니니까 .......... 모라고?
    public EmpDaoImpl(Connection conn) {
        this.conn = conn;
    }

    private EmpDto mapRow(ResultSet rs) throws Exception {
        EmpDto empD = new EmpDto();

        int empno = rs.getInt("empno");
        String ename = rs.getString("ename");
        String job = rs.getString("job");
        java.sql.Date hiredate = rs.getDate("hiredate");
        Integer mgr = rs.getInt("mgr");
        BigDecimal sal = rs.getBigDecimal("sal");
        BigDecimal comm = rs.getBigDecimal("comm");
        BigDecimal deptno = rs.getBigDecimal("deptno");

        empD.setEmpno(empno);
        empD.setEname(ename);
        empD.setJob(job);
        empD.setHiredate(hiredate);
        empD.setMgr(rs.getObject("mgr", Integer.class));
        if (sal != null) empD.setSal(sal.doubleValue());
        if (comm != null) empD.setComm(comm.doubleValue());
        if (deptno != null) empD.setDeptno(deptno.intValue());


        return empD;
    }


    @Override
    public List<EmpDto> findAllOrderEmpno() throws Exception {
        //Connection은 여기서 닫을 생각이 업서요 ------------ 이게 무슨 말이쥐?
        //PreparedStatement나 Statement는 함수단위로 닫아욥. ⇒ 왜? 다른 쿼리실행과 연계가 안되려고 ~ ~ !
        List<EmpDto> emps = null;
        String sql = "SELECT * FROM EMP ORDER BY empno ASC";
        try (PreparedStatement ps = conn.prepareStatement(sql);) {
            try (ResultSet rs = ps.executeQuery()) {
                //매핑
                emps = new ArrayList<>(); //실행했으니까 문제 없어 ~ ~ -------- ???
                while (rs.next()) {

                    /*int empno=rs.getInt("empno");
                    String ename=rs.getString("ename");
                    String job=rs.getString("job");
                    java.sql.Date hiredate=rs.getDate("hiredate");
                    //BigDecimal mgr=rs.getBigDecimal("mgr");
                    Integer mgr=rs.getInt("mgr");
                    *//*Object sal=rs.getObject("sal");
                    Object comm=rs.getObject("comm");
                    Object deptno=rs.getObject("deptno");*//*
                    BigDecimal sal=rs.getBigDecimal("sal");
                    BigDecimal comm=rs.getBigDecimal("comm");
                    BigDecimal deptno=rs.getBigDecimal("deptno");

                    //객체 만들게 ~ ~
                    EmpDto emp=new EmpDto();
                    emp.setEmpno(empno);
                    emp.setEname(ename);
                    emp.setJob(job);
                    emp.setHiredate(hiredate);
//                    emp.setMgr(mgr);
                    //if(mgr!=null) emp.setMgr(mgr.intValue());
                    emp.setMgr(rs.getObject("mgr",Integer.class));
                    if(sal!=null) emp.setSal(sal.doubleValue());
                    if(comm!=null) emp.setComm(comm.doubleValue());
                    if(deptno!=null) emp.setDeptno(deptno.intValue());*/

                    //위 코드들 매핑할게 ~ ~
                    EmpDto emp = mapRow(rs);
                    emps.add(emp);
                }
            }
        }
        return emps;
    }

    @Override
    public EmpDto findById(int empno) throws Exception {
        EmpDto emp = null;
        String sql = "SELECT * FROM EMP WHERE EMPNO=?";
        try (PreparedStatement ps = conn.prepareStatement(sql);) {
            ps.setInt(1, empno);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    emp = mapRow(rs);
                }
            }
        }
        return emp;
    }

    @Override
    public int insert(EmpDto emp) throws Exception {
        int insert = 0;
        String sql = "INSERT INTO EMP (EMPNO, ENAME, JOB, MGR, HIREDATE, SAL, COMM, DEPTNO) VALUES (?,?,?,?,?,?,?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql);) {
            //수데이터(기본형): not null, pk -------------------------- ?
            ps.setInt(1, emp.getEmpno()); //왜 emp.get() . . . ?
            ps.setString(2, emp.getEname());
            ps.setString(3, emp.getJob());
            ps.setObject(4, emp.getMgr()); //수데이터인데 null 허용할게(int 대신 Object)
            ps.setDate(5, emp.getHiredate());
            ps.setObject(6, emp.getSal());
            ps.setObject(7, emp.getComm());
            ps.setObject(8, emp.getDeptno());
            insert = ps.executeUpdate();
        }
        return insert;
    }

    @Override
    public int update(EmpDto emp) throws Exception {
        int excute = 0;
        String sql="UPDATE EMP SET ENAME=?, JOB=?, HIREDATE=?, SAL=?, COMM=?, DEPTNO=?, MGR=? WHERE EMPNO=?";
        try (PreparedStatement ps = conn.prepareStatement(sql);) {
            ps.setString(1, emp.getEname());
            ps.setString(2, emp.getJob());
            ps.setDate(3, emp.getHiredate());
            ps.setObject(4, emp.getSal());
            ps.setObject(5, emp.getComm());
            ps.setObject(6, emp.getDeptno());
            ps.setObject(7, emp.getMgr());
            ps.setInt(8, emp.getEmpno());
            excute=ps.executeUpdate();
        }
        return excute;
    }

    @Override
    public int delete(int empno) throws Exception {
        int excuteDel = 0;
        String sql = "DELETE FROM EMP WHERE EMPNO=?";
        try (PreparedStatement ps = conn.prepareStatement(sql);) {
            ps.setInt(1, empno);
            excuteDel=ps.executeUpdate();
        }
        return excuteDel;
    }

    @Override
    public int updateMgrSetNullByMgr(int empno) throws Exception {
        int updateMgr=0;
        String sql = "UPDATE EMP SET MGR=NULL WHERE MGR=?";
        try (PreparedStatement ps = conn.prepareStatement(sql);) {
            ps.setInt(1, empno);
            updateMgr=ps.executeUpdate();
        }
        return updateMgr;
    }
}
