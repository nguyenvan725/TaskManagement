package view;

/**
 *
 * @author Nguyen Van
 */
public class TaskView {

    private String body;
    private String header;

    //setter
    public void setBody(String body) {
        this.body = body;
    }

    public void setHeader(String header) {
        this.header = header;
    }

    //ham hien thi task
    public void displayTask() {
        System.out.println(header);
        System.out.println(body);
    }

}
