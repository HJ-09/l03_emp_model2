package com.smu.l03_emp_model2.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBFactory {
    private static Connection conn;
    private static String oracleUrl="jdbc:oracle:thin:@//localhost:1521/XEPDB1";
    private static String oracleUser="scott";
    private static String oraclePw="tiger";
    private static String oracleDriver="oracle.jdbc.OracleDriver";

    //Junit 으로 테스트 레츠고~~
    //└─ 마우스 오른쪽-생성-테스트


    public static Connection getConn() throws SQLException, ClassNotFoundException { //오라클 찾으라고 ClassNot어쩌고 예외 추가
        if(conn==null || conn.isClosed()){
            Class.forName(oracleDriver); //오라클 클래스 찾아주셈!
            conn= DriverManager.getConnection(oracleUrl,oracleUser,oraclePw);
        }
        return conn;
    }
    //└─ 싱글톤 → 한 번 만들어놓고 객체를 계속 사용하기 위한 디자인패턴을 말함! >>안전하게<<
}
