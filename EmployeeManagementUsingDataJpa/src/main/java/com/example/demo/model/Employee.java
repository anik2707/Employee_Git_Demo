//package com.example.demo.model;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//import jakarta.validation.constraints.Max;
//import jakarta.validation.constraints.Min;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotEmpty;
//import jakarta.validation.constraints.Size;
//
//@Entity
//@Table(name="cts_emp_info")
//public class Employee {
//	
//	@Id
//    @Column(name="empno")
//	@Min(value = 1,message="Emp Id cannot Be -ve")
//	private int empId;
//	@NotBlank(message = "name cannot be Empty/Blank/Null")
//    @Column(name="ename",nullable = false, length = 10)
//	@Size(min=6,max=15,message ="Name Length must be (10)")
//	private String empName;
//	@Min(value = 10000,message = "Salary cannot be below 1000")
//	@Max(value = 100000,message = "Salary cannot be above 100000")
//	private int empSal;
//	private String empDesg;
//	
//	public Employee() {
//		// TODO Auto-generated constructor stub
//	}
//    public Employee(int empId, String empName, int empSal, String empDesg) {
//		super();
//		this.empId = empId;
//		this.empName = empName;
//		this.empSal = empSal;
//		this.empDesg = empDesg;
//	}
//	public int getEmpId() {
//		return empId;
//	}
//	public void setEmpId(int empId) {
//		this.empId = empId;
//	}
//	public String getEmpName() {
//		return empName;
//	}
//	public void setEmpName(String empName) {
//		this.empName = empName;
//	}
//	public int getEmpSal() {
//		return empSal;
//	}
//	public void setEmpSal(int empSal) {
//		this.empSal = empSal;
//	}
//	public String getEmpDesg() {
//		return empDesg;
//	}
//	public void setEmpDesg(String empDesg) {
//		this.empDesg = empDesg;
//	}
//	
//	
//	
//}

package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "cts_emp_info")
//@Getter
//@Setter
//@ToString
@Data //@getter setter @required ArgsConstructor
@AllArgsConstructor
@NoArgsConstructor







public class Employee {

    @Id
    @Column(name = "empno", nullable = false)
    @Min(value = 1, message = "Emp Id cannot be negative or zero")
    private int empId;

    @NotBlank(message = "Name cannot be empty/blank/null")
    @Column(name = "ename", nullable = false, length = 10) // DB length = 10
    @Size(min = 6, max = 10, message = "Name length must be between 6 and 10")
    private String empName;

    @Column(name = "emp_sal", nullable = false)
    @Min(value = 10000, message = "Salary cannot be below 10000")
    @Max(value = 100000, message = "Salary cannot be above 100000")
    private int empSal;

    @NotBlank(message = "Designation cannot be empty/blank/null")
    @Column(name = "edesg", nullable = false, length = 50) // <-- map to DB column 'edesg'
    private String empDesg;

    //public Employee() {
        // default constructor
    }

//    public Employee(int empId, String empName, int empSal, String empDesg) {
//        super();
//    	this.empId = empId;
//        this.empName = empName;
//        this.empSal = empSal;
//        this.empDesg = empDesg;
//    }
//
//    public int getEmpId() {
//        return empId;
//    }
//    public void setEmpId(int empId) {
//        this.empId = empId;
//    }
//
//    public String getEmpName() {
//        return empName;
//    }
//    public void setEmpName(String empName) {
//        this.empName = empName;
//    }
//
//    public int getEmpSal() {
//        return empSal;
//    }
//    public void setEmpSal(int empSal) {
//        this.empSal = empSal;
//    }
//
//    public String getEmpDesg() {
//        return empDesg;
//    }
//    public void setEmpDesg(String empDesg) {
//        this.empDesg = empDesg;
//    }
//
//    @Override
//    public String toString() {
//        return "Employee{" +
//                "empId=" + empId +
//                ", empName='" + empName + '\'' +
//                ", empSal=" + empSal +
//                ", empDesg='" + empDesg + '\'' +
//                '}';
//    }
//}
