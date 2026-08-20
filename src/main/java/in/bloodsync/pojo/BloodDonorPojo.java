package in.bloodsync.pojo;

public class BloodDonorPojo {
    private int donorId;
    private String name;
    private String bloodType;
    private String city;
    private String contact;
    private String email;
    private int bloodUnit;

    public int getDonorId() {
        return donorId;
    }
    public void setDonorId(int donorId) {
        this.donorId = donorId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getBloodType() {
        return bloodType;
    }
    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public String getContact() {
        return contact;
    }
    public void setContact(String contactNumber) {
        this.contact = contactNumber;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getBloodUnit() {
        return bloodUnit;
    }
    public void setBloodUnit(int bloodUnit) {
        this.bloodUnit = bloodUnit;
    }
}
