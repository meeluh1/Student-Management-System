public class Student{
    private int id;
    private String name;
    private String contactInfo;
    private String dateOfBirth;



    public Student(int id, String name, String contactInfo, String dateOfBirth){
        this.id = id;
        this.name = name;
        this.contactInfo = contactInfo;
        this.dateOfBirth= dateOfBirth;
    }

    public int getId(){
    return id;
    }

    public void setId(){
    this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public void setName(){
        this.name=name;

    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
}
