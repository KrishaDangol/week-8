
/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
    private String name;
    private int id;
    private String address;
    private long phoneNumber;
    private static String collegeName="islington";
    //constructor
    public Student(String name, int id, String address, long phoneNumber, String collegeName){
         this.name = name;
         this.id = id;
         this.address = address;
         this.phoneNumber= phoneNumber;
         this.collegeName= collegeName;
    }
    
    //setters and getters methods
    
    public void setName(String name){
      this.name=name;  
    }
    
    public String getName(){
        return this.name;
    }
    
    //id
    public void setId(int id){
      this.id=id;  
    }
    
    public int getId(){
        return this.id;
    }
    
    public void setAddress(String address){
      this.address=address;  
    }
    
    public String getAddress(){
        return this.address;
    }
    public void setPhoneNumber(long phoneNumber){
      this.phoneNumber=phoneNumber;  
    }
    
    public long getPhoneNumber(){
        return this.phoneNumber;
    }
    public void setCollegeName(long phoneNumber){
      this.collegeName=collegeName;  
    }
    
    public String getCollegeName(){
        return this.collegeName;
    }
    //display student info
    public void displayInfo(){
        System.out.println("the name of student is: "+this.name);
        System.out.println("the id of student is: "+this.id);
        System.out.println("the address of student is: "+this.address);
    }
}