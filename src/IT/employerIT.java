package IT;
import modul.Personall.person;
public class employerIT extends person {
    public employerIT(String cccd, String name, double age, String hometown) {
        super(cccd, name, age, hometown);
    }
    protected double earn;
    protected  String skill;

    public employerIT(String cccd, String name, double age, String hometown, double earn, String skill) {
        super(cccd, name, age, hometown);
        this.earn = earn;
        this.skill = skill;
    }

    @Override
    public String cccd() {
        return null;
    }

    @Override
    public String getname() {
        return null;
    }

    @Override
    public Double age() {
        return null;
    }

    @Override
    public String Hometown() {
        return null;
    }
}
