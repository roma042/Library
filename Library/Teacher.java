package Library;

public class Teacher extends BasicUser{
    private String level;
    private String courseTaught;
    private String qualification;

    public String getLevel() {return level;}

    public void setLevel(String level) {
        this.level = level;
    }

    public String getCourseTaught() {
        return courseTaught;
    }

    public void setCourseTaught(String courseTaught) {
        this.courseTaught = courseTaught;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public Teacher() {
    }
}
