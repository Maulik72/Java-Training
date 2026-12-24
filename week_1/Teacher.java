package week_1;
public class Teacher
{

    int teacherId;
    String subject;
    String course;
    String department;

    public Teacher(int teacherId, String subject, String course, String department)
    {
        this.teacherId = teacherId;
        this.subject = subject;
        this.course = course;
        this.department = department;
    }

    public int getTeacherId()
    {
        return teacherId;
    }
    
    public String getSubject()
    {
        return subject;
    }
    public String getCourse()
    {
        return course;
    }
    public String getDepartment()
    {
        return department;
    }

    public void setTeacherId(int teacherId)
    {
        this.teacherId = teacherId;
    }

    public void setCourse(String course)
    {
        this.course = course;
    }

    public void setDepartment(String department)
    {
        this.department = department;
    }

    public void setSubject(String subject)
    {
        this.subject = subject;
    }

    @Override
    public String toString() {
        return "teacherId :- "+teacherId+"  course :- "+course+" department :-"+department+" subject :-"+subject;
    }
}
