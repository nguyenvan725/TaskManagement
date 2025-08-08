package dto;

/**
 *
 * @author Nguyen Van
 */
public class TaskDTO {

    private int id;
    private String name;
    private int typeId;
    private String date;
    private double planFrom;
    private double planTo;
    private String assign;
    private String reviewer;
    //contructor khong tham so

    public TaskDTO() {
    }
    //contructor co tham so

    public TaskDTO(int id, String name, int typeId, String date, double planFrom, double planTo, String assign, String reviewer) {
        this.id = id;
        this.name = name;
        this.typeId = typeId;
        this.date = date;
        this.planFrom = planFrom;
        this.planTo = planTo;
        this.assign = assign;
        this.reviewer = reviewer;
    }
    //getter, setter

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTypeId() {
        return typeId;
    }

    public String getDate() {
        return date;
    }

    public double getPlanFrom() {
        return planFrom;
    }

    public double getPlanTo() {
        return planTo;
    }

    public String getAssign() {
        return assign;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTypeId(int typeId) {
        this.typeId = typeId;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setPlanFrom(double planFrom) {
        this.planFrom = planFrom;
    }

    public void setPlanTo(double planTo) {
        this.planTo = planTo;
    }

    public void setAssign(String assign) {
        this.assign = assign;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

}
