package week_1;
/*Borrowable an interface because it Defines's contract an behavior for classes that implement it
they should be borrowable and must override these methods
*/
public interface Borrowable {
    public boolean borrowItem(Member m);
    public boolean returnItem(Member m);
}
