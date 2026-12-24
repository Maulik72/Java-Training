package week_1;
public class Student {
    private int id;
    private String name;
    private String course;
    private String department;
    private int year;

    public Student(int id, String name, String course, String department, int year) {
        this.setId(id);
        this.setName(name);
        this.setCourse(course);
        this.setDepartment(department);
        this.setYear(year);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if(id <= 0)
        {
            throw new IllegalArgumentException("Id can't be negative or 0");
        }
        else
        {
            this.id = id;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null || name.isBlank())
        {
            throw new IllegalArgumentException("Invalid name");
        }
        else
        {
            this.name = name;
        }
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        if(course == null || course.isBlank())
        {
            throw new IllegalArgumentException("invalid course name");
        }
        else
        {
            this.course = course;
        }
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if(department == null || course.isBlank())
        {
            throw new IllegalArgumentException("invalid Department");
        }
        else
        {
            this.course = course;
        }
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if(year<=0 || year>10)
        {
            throw new IllegalArgumentException("invalid year");
        }
        else
        {
            this.year = year;
        }
    }

    @Override
    public String toString() {
        return "Student Id :-"+this.id+" Student Name :-"+this.name;
    }
}