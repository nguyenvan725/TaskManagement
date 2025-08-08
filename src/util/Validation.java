package util;

import constants.Message;
import exception.SystemException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 *
 * @author Nguyen Van
 */
public class Validation {

    private Validation() {
    }

    // Kiểm tra số nguyên trong chuỗi, ném ngoại lệ nếu không hợp lệ
    public static int checkInputInt(String input, int min, int max) throws SystemException {
        try {
            int value = Integer.parseInt(input.trim());
            if (value < min || value > max) {
                throw new SystemException(Message.MSG_MENU);
            } else {
                return value;
            }
        } catch (NumberFormatException e) {
            throw new SystemException(Message.MSG_MENU);
        }
    }

    // Kiểm tra chuỗi có rỗng không, ném ngoại lệ nếu rỗng
    public static String checkInputString(String input) throws SystemException {
        if (input == null || input.trim().isEmpty()) {
            throw new SystemException(Message.MSG_MENU);
        }
        return input;
    }

    // Kiểm tra ngày, ném ngoại lệ nếu không hợp lệ
    public static String checkDate(String input) throws SystemException {
        try {
            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate date = LocalDate.parse(input.trim(), format);
            LocalDate now = LocalDate.now(); // Dựa trên ngày hiện tại: 18/06/2025, 10:18 PM +07
            if (date.isBefore(now)) {
                throw new SystemException(Message.MSG_MENU);
            } else {
                return input;
            }
        } catch (DateTimeParseException e) {
            throw new SystemException(Message.MSG_MENU);
        }
    }

    // Kiểm tra thời gian bắt đầu từ chuỗi, ném ngoại lệ nếu không hợp lệ
    public static double checkFrom(String input) throws SystemException {
        try {
            double value = Double.parseDouble(input.trim());
            if (value % 0.5 != 0 || value < 8 || value > 17.5) {
                throw new SystemException(Message.MSG_MENU);
            } else {
                return value;
            }
        } catch (NumberFormatException e) {
            throw new SystemException(Message.MSG_MENU);
        }
    }

    // Kiểm tra thời gian kết thúc từ chuỗi, ném ngoại lệ nếu không hợp lệ
    public static double checkTo(String input, double from) throws SystemException {
        try {
            double value = Double.parseDouble(input.trim());
            if (value % 0.5 != 0 || value < 8 || value > 17.5 || value <= from) {
                throw new SystemException(Message.MSG_MENU);
            } else {
                return value;
            }
        } catch (NumberFormatException e) {
            throw new SystemException(Message.MSG_MENU);
        }
    }
}
