
import constants.Message;
import controller.TaskController;
import dto.TaskDTO;
import java.util.Scanner;
import util.Validation;
import exception.SystemException;

/**
 *
 * @author Nguyen Van
 */
public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        TaskDTO dto = new TaskDTO();
        TaskController controller = new TaskController();

        // Hiển thị menu
        System.out.println(Message.MSG_MENU);

        while (true) {
            try {
                //nhap choice
                System.out.print("Enter your choice: ");
                String input = sc.nextLine().trim();
                int choice = Validation.checkInputInt(input, 1, 4);
                dto = new TaskDTO();

                switch (choice) {
                    case 1://add task
                        //nhap ten
                        while (true) {
                            try {
                                System.out.print("Requirement Name: ");
                                input = sc.nextLine().trim();
                                dto.setName(Validation.checkInputString(input));
                                break;
                            } catch (Exception e) {
                                System.err.println(e.getMessage());
                            }
                        }
                        //nhap type
                        while (true) {
                            try {
                                System.out.print("Task Type: ");
                                input = sc.nextLine().trim();
                                dto.setTypeId(Validation.checkInputInt(input, 1, 4));
                                break;
                            } catch (Exception e) {
                                System.err.println(e.getMessage());
                            }
                        }

                        //nhap date
                        while (true) {
                            try {
                                System.out.print("Date: ");
                                input = sc.nextLine().trim();
                                dto.setDate(Validation.checkDate(input));
                                break;
                            } catch (Exception e) {
                                System.err.println(e.getMessage());
                            }
                        }

                        //nhap from
                        while (true) {
                            try {
                                System.out.print("From: ");
                                input = sc.nextLine().trim();
                                dto.setPlanFrom(Validation.checkFrom(input));
                                break;
                            } catch (Exception e) {
                                System.err.println(e.getMessage());
                            }
                        }

                        //nhap to
                        while (true) {
                            try {
                                System.out.print("To: ");
                                input = sc.nextLine().trim();
                                dto.setPlanTo(Validation.checkTo(input, dto.getPlanFrom()));
                                break;
                            } catch (Exception e) {
                                System.err.println(e.getMessage());
                            }
                        }

                        //nhap assign
                        while (true) {
                            try {
                                System.out.print("Assignee: ");
                                input = sc.nextLine().trim();
                                dto.setAssign(Validation.checkInputString(input));
                                break;
                            } catch (Exception e) {
                                System.err.println(e.getMessage());
                            }
                        }

                        //nhap reviewer
                        while (true) {
                            try {
                                System.out.print("Reviewer: ");
                                input = sc.nextLine().trim();
                                dto.setReviewer(Validation.checkInputString(input));
                                break;
                            } catch (Exception e) {
                                System.err.println(e.getMessage());
                            }
                        }

                        //truyen du lieu cho controller
                        controller.setInputData(dto);
                        controller.addTask();
                        System.err.println("Add successful");
                        break;

                    case 2:
                        System.out.print("Enter ID: ");
                        input = sc.nextLine().trim();
                        dto.setId(Validation.checkInputInt(input, 1, Integer.MAX_VALUE));
                        controller.setInputData(dto);
                        try {
                            controller.deleteTask();
                            System.out.println("Successful");
                        } catch (SystemException e) {
                            System.err.println(e.getMessage());
                        }
                        break;
                    case 3:
                        controller.showTask();
                        System.out.println("Successful");
                        break;
                    case 4:
                        return;
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
    }

}
