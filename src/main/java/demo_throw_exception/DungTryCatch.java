package demo_throw_exception;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class DungTryCatch {
    public static void main(String[] args) {
        Date birthday = null;

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào ngày sinh của bạn: ");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            birthday = sdf.parse(sc.nextLine());
        } catch (ParseException e) {
            e.printStackTrace();
            System.out.println("Kiểu ngày tháng không đúng định dạng");
        }
        if(birthday != null) {
            System.out.println("Ngày sinh của bạn: "+sdf.format(birthday));
        }else{
            System.out.println("Dữ liệu ngày sinh chưa nhập đúng");
        }
    }
}
