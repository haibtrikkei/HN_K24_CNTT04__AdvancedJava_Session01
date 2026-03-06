package demo_validate_input;

import java.util.Scanner;

public class Validate_Input_Number {
    public static void main(String[] args) throws Exception {
        int number;
        Scanner sc = new Scanner(System.in);

        while(true){
            sc = new Scanner(System.in);
            try{
                System.out.println("Nhập vào 1 số nguyên: ");
                String strNumber = sc.nextLine();
                if(strNumber.isEmpty()){
                    System.out.println("Bạn phải nhập dữ liệu");
                }else{
                    number = Integer.parseInt(strNumber);
                    break;
                }
            }catch(Exception e){
                System.out.println("Bạn phải nhập vào là số!");
            }
        }
        if(number == -1) {
            throw new Exception("Không xử lý với -1");
        }
        System.out.println("Số bạn nhập vào: "+number);
    }
}
