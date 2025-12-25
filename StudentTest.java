
/**
 * Write a description of class StudentTest here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StudentTest
{
    public static void main(String[] args){
        Student st1= new Student("krisha", 101, "kathmandu",12345,"islington");
        st1.displayInfo();
        
        st1.setName("kristina");
        st1.setId(102);
        st1.setAddress("bhaktapur");
        st1.setPhoneNumber(54321);
        
        
    }
}