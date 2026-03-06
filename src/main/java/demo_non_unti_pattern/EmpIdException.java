package demo_non_unti_pattern;

public class EmpIdException extends Exception {
    public EmpIdException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "Nhập dữ liệu chưa đúng - Mã nhân viên gồm 4 kí tự, bắt đầu bằng chữ E";
    }
}
