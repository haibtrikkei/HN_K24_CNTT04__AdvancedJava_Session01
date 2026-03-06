package demo_validate_input;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validate_Input_Email {
    public static void main(String[] args) {
        String email;
        Scanner sc = new Scanner(System.in);

        Pattern p = Pattern.compile("^[a-zA-Z][._\\w]*@\\w{3,}.\\w{2,5}(.\\w{2,5})?$");
        Matcher m;

        while(true){
            System.out.println("Nhập vào địa chỉ email: ");
            email = sc.nextLine();
            if(email.isBlank()){
                System.out.println("Bạn phải nhập vào dữ liệu");
            }else{
                m = p.matcher(email);
                if(!m.find()){
                    System.out.println("Email chưa đúng định dạng");
                }else{
                    break; //Dữ liệu nhập đúng, Ngắt vòng lặp
                }
            }
        }
        System.out.println("Email của bạn: "+email);
    }
}
