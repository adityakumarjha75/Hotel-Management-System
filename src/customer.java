public class customer {

    private int id;
    private String name;
    private String phone;
    private String address;
    private String adhar;

    public customer(String name, String phone, String address, String adhar) {
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.adhar = adhar;
    }

    public customer(int id, String name, String phone,
                    String address, String adhar) {

        this.id = id;
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.adhar = adhar;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getAdhar() {
        return adhar;
    }
}
