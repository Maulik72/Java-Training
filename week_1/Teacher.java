package week_1;

public class Teacher
{

    private int teacherId;
    private String subject;
    private String course;
    private String department;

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
        if(teacherId <= 0)
        {
            throw new IllegalArgumentException("invalid id");
        }
        else
        {
            this.teacherId = teacherId;
        }
    }

    public void setCourse(String course)
    {
        if(course == null || course.isBlank())
        {
            throw new IllegalArgumentException("invalid course");
        }
        else
        {
            this.course = course;
        }
    }

    public void setDepartment(String department)
    {
        if(department ==  null || department.isBlank())
        {
            throw new IllegalArgumentException("invalid department");
        }
        else {
            this.department = department;
        }
    }

    public void setSubject(String subject)
    {
        if(subject == null || subject.isBlank())
        {
            throw new IllegalArgumentException("invalid subject");
        }
        else
        {
            this.subject = subject;
        }
    }

    @Override
    public String toString() {
        return "teacherId :- "+teacherId+"  course :- "+course+" department :-"+department+" subject :-"+subject;
    }
}
