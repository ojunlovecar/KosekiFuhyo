package app.kosekifuhyo;

import java.util.List;

/** 戸籍の附票。 */
public record Fuhyo(int id, String honseki, String hittousha, List<Person> persons) {

    public int getId() {
        return id;
    }

    public String getHonseki() {
        return honseki;
    }

    public String getHittousha() {
        return hittousha;
    }

    public List<Person> getPersons() {
        return persons;
    }
}
