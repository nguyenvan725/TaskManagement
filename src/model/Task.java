package model;

import constants.TypeName;

/**
 *
 * @author Nguyen Van
 */
public class Task {

    private int id;
    private String name;
    private TypeName typeId;
           
    private String date;
    private double planFrom;
    private double planTo;
    private String assign;
    private String reviewer;

    //contructor khong tham so
    public Task() {
    }

    //contructor co tham so
    public Task(int id, String name, TypeName typeId, String date, double planFrom, double planTo, String assign, String reviewer) {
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

    public TypeName getTypeId() {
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

    public void setTypeId(TypeName typeId) {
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

    //ham tinh thoi gian
    public double getTime() {
        return planTo - planFrom;
    }

//    //ham lay ve taskname
//    public String taskName() {
//        String taskName = "";
//        switch (typeId) {
//            case 1:
//                taskName = "Code";
//                break;
//            case 2:
//                taskName = "Test";
//                break;
//            case 3:
//                taskName = "Design";
//                break;
//            case 4:
//                taskName = "Review";
//                break;
//        }
//        return taskName;
//    }
    

    //ham hien thi 
    @Override
    public String toString() {
        return String.format("%d %-5s %-10s %-15s %-15.1f %-10s %-10s\n", getId(), getName(), getTypeId().getName(), getDate(), getTime(), getAssign(), getReviewer());
    }

}
