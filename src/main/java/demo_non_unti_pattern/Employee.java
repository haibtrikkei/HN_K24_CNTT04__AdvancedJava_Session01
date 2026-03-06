package demo_non_unti_pattern;

import java.util.Scanner;

public class Employee {
    private String empId;

    // constructor

    // get/set

    public void input(){
        Scanner sc = new Scanner(System.in);

        //Nhập dữ liệu empId và validate cho nó
        empId = inputEmpId(sc);
    }

    private String inputEmpId(Scanner sc) {
        EmpIdException ex = new EmpIdException("Nhập dữ liệu chưa đúng - Mã nhân viên gồm 4 kí tự, bắt đầu bằng chữ E");
        while(true){
            System.out.println("Nhập vào mã nhân viên: ");
            String empId = sc.nextLine();
            if(empId.isBlank()){
                System.out.println("Bạn phải nhập dữ liệu");
            }else{
                if(empId.length()!=4){
                    System.out.println(ex.getMessage());
                }else if (!empId.startsWith("E")){
                    System.out.println(ex.getMessage());
                }else{
                    return empId;
                }
            }
        }
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId='" + empId + '\'' +
                '}';
    }
}
