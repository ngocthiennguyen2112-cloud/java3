package lec8_ObjectsAndClasses.Example2;
public class student {
    private String fullname;
    private int ID;

    public student(String fullname, int ID) {
        this.fullname = fullname;
        this.ID = ID;
    }

    public void displayDetails() {
        System.out.println("Ho va ten: " + fullname + ", Ma so sinh vien: " + ID);
    }
}
