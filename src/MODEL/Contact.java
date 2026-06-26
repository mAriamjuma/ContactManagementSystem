package MODEL;
public class Contact{
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private String phonenumber;

    public void  setId(int id){
        this.id = id;
    }
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setAddress(String address){
        this.address = address;
    }
    public void setPhonenumber(String phonenumber){
        this.phonenumber = phonenumber;
    }
    public int getId(){
        return id;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public String getEmail(){
        return email;
    }
    public String getAddress(){
        return address;
    }
    public String getPhonenumber(){
        return phonenumber;
    }
    public String toString(){
        return "ID:"+ id +
                "|FirstName:" + firstName +
                "|Last Name:" + lastName +
                "|Email:" + email +
                "|Address:" + address +
                "|PhoneNumber:" + phonenumber;
    }
}