package modul.Personall;

public class person implements Persons{
    protected String cccd;
    protected String name;
    protected  double age;
    protected  String hometown;

    public person(String cccd, String name, double age, String hometown) {
        this.cccd = cccd;
        this.name = name;
        this.age = age;
        this.hometown = hometown;
    }

    @Override
    public String cccd() {
        return cccd;
    }

    @Override
    public String getname() {
        return name;
    }

    @Override
    public Double age() {
        return age;
    }

    @Override
    public String Hometown() {
        return hometown;
    }
}
