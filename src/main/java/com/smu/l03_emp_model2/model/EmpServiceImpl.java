package com.smu.l03_emp_model2.model;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class EmpServiceImpl implements EmpService{
    private final Connection conn;
    private final EmpDao empDao;
    public EmpServiceImpl(Connection conn) {
        this.conn = conn;
        this.empDao=new EmpDaoImpl(conn);
    }

    @Override
    public List<EmpDto> readAll() throws Exception {
        return empDao.findAllOrderEmpno();
    }

    @Override
    public EmpDto readById(int empno) throws Exception {
        return empDao.findById(empno);
    }

    @Override
    public boolean register(EmpDto emp) throws Exception {
        //유효성검사 레츠고 ⇒ EmpValidBean → 서블릿에서 할게 ^-^
//        if (emp.getEmpno()<=0) throw new IllegalArgumentException("사번은 0보다 커야합니다.");

        //우선, EmpValidBean 패스하고 구상해볼게
        //empno가 7788로 등록하려고 해. ⇒ 이미 있는지 확인해야겠쥐!?
        //mgr=4444;로 등록하려고 해. ⇒ 존재하는 번호인지 확인해야겠쥐!?
        //deptno=11;로 등록하려고 해. ⇒ 존재하는 번호인지 확인해야겠쥐!? (구현x DeptDao.findId)
        //없으면 오류가 떠야겠즤~~~
        //레츠고~~~
        EmpDto existEmp = empDao.findById(emp.getEmpno());
        if (existEmp!=null) throw new IllegalArgumentException("이미 존재하는 사번입니다.");
        if (emp.getMgr()!=null) {
            EmpDto existMgr = empDao.findById(emp.getMgr());
            if (existMgr==null) throw new IllegalArgumentException("존재하지 않는 상사사번입니다.");
        }
        //deptno는 구현 안해뒀으니 패스할게~~~
        int excute=empDao.insert(emp); //DML 하나니까 트랜잭션 필요x
        return excute==1;
    }

    @Override
    public boolean modify(EmpDto emp) throws Exception {
        //empno가 7788로 등록하려고 해. ⇒ 이미 있는지 확인해야겠쥐!? 있어야겠즤?!
        //mgr=4444;로 등록하려고 해. ⇒ 존재하는 번호인지 확인해야겠쥐!?
        //deptno=11;로 등록하려고 해. ⇒ 존재하는 번호인지 확인해야겠쥐!?

        EmpDto existEmp = empDao.findById(emp.getEmpno());
        if (existEmp==null) throw new IllegalArgumentException("존재하지 않는 사번입니다.");
        if (emp.getMgr()!=null) { //상ㅅㅏ번호 바꿀 수도 있쟌아
            EmpDto existMgr = empDao.findById(emp.getMgr());
            if (existMgr==null) throw new  IllegalArgumentException("존재하지 않는 상사사번입니다.");
        }
        int excute=empDao.update(emp);

        return excute==1;
    }

    @Override
    public boolean remove(int empno) throws Exception {
        //내가 삭제될건데, 누가 날 참조하고 있네?_! ⇒ 참조의 무결성 위반 홀롱 ㅠ..
        //위반하지 않으려면 날 참조하고 있는 친구를 삭제해야해. 아니면 나를 참조 중인 레코드를 null로 바꾸고 삭제..? 홀랭 ㅠ

        try{
            conn.setAutoCommit(false); //자동커밋은 삭제할게
            conn.commit(); //커밋할게.

            int excuteSetNull=empDao.updateMgrSetNullByMgr(empno);
            System.out.println("상사가 null이 된 사원 수 :"+excuteSetNull); //안내문 정도?

            //mgr 삭제해볼게 ~
            int excute=empDao.delete(empno);

            return excute==1; //try-catch 말고도 코드가(?) 많으면 밖에 있어야 되는데 그게 아니면 try 안에 있어도 댐
        }catch (SQLException e){
            conn.rollback(); //오류 생기면 롤백
            throw e; //오류나면 책임전가 할게 ~ (??)
        }finally {
            conn.commit();
            conn.setAutoCommit(true);
        }
//            return false;

    }
}
