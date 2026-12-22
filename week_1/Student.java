public class Student implements Comparable<Student>
{

    int studentId;
    String name;
    String course;
    int semester;

    public Student(int studentId, String name, String course, int semester)
    {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.semester = semester;
    }

    public int getStudentId()
    {
        return studentId;
    }

    public String getName()
    {
        return name;
    }

    public String getCourse()
    {
        return course;
    }

    public int getSemester()
    {
        return semester;
    }


    public void setStudentId(int studentId)
    {
        this.studentId = studentId;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setCourse(String course)
    {
        this.course = course;
    }

    public void setSemester(int semester)
    {
        this.semester = semester;
    }

    @Override
    public String toString() {
        
        return "studentId :-"+studentId+"  semester :- "+semester+" course :- "+course+" semester :- "+semester;
    }

    @Override
    public int compareTo(Student arg0) {
        return this.studentId-arg0.studentId;
    }
}
