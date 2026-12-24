//Student class took 96 lines and writing it as record took 26 lines saving 70 lines
public record StudentRecord (int id,String name, String course, String department, int year) {
    public StudentRecord
    {
        if(id <= 0)
        {
            throw new IllegalArgumentException("invalid input");
        }
        if(name == null || name.isBlank())
        {
            throw new IllegalArgumentException("invalid input");
        }
        if(course == null || course.isBlank())
        {
            throw new IllegalArgumentException("invalid input");
        }
        if(department == null || department.isBlank())
        {
            throw new IllegalArgumentException("invalid input");
        }
        if(year <=0 || year > 10)
        {
            throw new IllegalArgumentException("invalid input");
        }
    }
}
