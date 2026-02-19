package ExComposicaoEnum2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Client {
    private String name;
    private String email;
    private Date birthDate;

    public Client () {}

    public Client(String name, String email, Date birthDate) {
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBirthDate() {

        return String.valueOf(birthDate.getDate())+"/"+String.valueOf(birthDate.getMonth()+1)+"/"+String.valueOf(birthDate.getYear());
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }
}
