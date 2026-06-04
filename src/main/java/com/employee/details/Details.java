package com.employee.details;

import java.util.Scanner;

import com.employee.services.AccountManagement;

public class Details {
	private String EMPNO;
	private String ENAME;
	private String JOB;
	private String MGR;
	private String HIREDATE;
	private Integer SAL;
	private Integer COMM;
	private Integer DEPTNO;
	public Details(String eMPNO, String eNAME, String jOB, String mGR, String hIREDATE, Integer sAL, Integer cOMM,
			Integer dEPTNO) {
		super();
		EMPNO = eMPNO;
		ENAME = eNAME;
		JOB = jOB;
		MGR = mGR;
		HIREDATE = hIREDATE;
		SAL = sAL;
		COMM = cOMM;
		DEPTNO = dEPTNO;
	}
	public String getEMPNO() {
		return EMPNO;
	}
	public void setEMPNO(String eMPNO) {
		EMPNO = eMPNO;
	}
	public String getENAME() {
		return ENAME;
	}
	public void setENAME(String eNAME) {
		ENAME = eNAME;
	}
	public String getJOB() {
		return JOB;
	}
	public void setJOB(String jOB) {
		JOB = jOB;
	}
	public String getMGR() {
		return MGR;
	}
	public void setMGR(String mGR) {
		MGR = mGR;
	}
	public String getHIREDATE() {
		return HIREDATE;
	}
	public void setHIREDATE(String hIREDATE) {
		HIREDATE = hIREDATE;
	}
	public Integer getSAL() {
		return SAL;
	}
	public void setSAL(Integer sAL) {
		SAL = sAL;
	}
	public Integer getCOMM() {
		return COMM;
	}
	public void setCOMM(Integer cOMM) {
		COMM = cOMM;
	}
	public Integer getDEPTNO() {
		return DEPTNO;
	}
	public void setDEPTNO(Integer dEPTNO) {
		DEPTNO = dEPTNO;
	}
	
	public static Details fetchDetails() {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter EMPLOYEE NUMBER");
		String EMPNO=sc.next();
		
		System.out.println("Enter EMPLOYEE NAME");
		String ENAME=sc.next();
		
		System.out.println("Enter EMPLOYEE DESIGNATION");
		String JOB=sc.next();
		
		System.out.println("Enter EMPLOYEE MANAGER EMPLOYEE NUMBER");
		String MGR=sc.next();
		
		System.out.println("Enter EMPLOYEE HIREDATE");
		String HIREDATE=sc.next();
		
		System.out.println("Enter EMPLOYEE SALARY");
		Integer SAL=sc.nextInt();
		
		System.out.println("Enter EMPLOYEE Commission in Numbers");
		Integer COMM=sc.nextInt();

		System.out.println("Enter EMPLOYEE DEPARTMENT NUMBER");
		Integer DEPTNO=sc.nextInt();
		
		return new Details(EMPNO, ENAME, JOB, MGR, HIREDATE, SAL, COMM, DEPTNO);
	}
	
	
}
