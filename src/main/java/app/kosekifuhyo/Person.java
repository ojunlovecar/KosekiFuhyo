package app.kosekifuhyo;

import java.time.LocalDate;
import java.util.List;

/** 附票に記載される人。住所履歴は古い順。 */
public record Person(String name, LocalDate birthDate, String sex, List<AddressHistory> histories) {

    public String getName() {
        return name;
    }

    public String getBirthDateText() {
        return DateText.of(birthDate);
    }

    public String getSex() {
        return sex;
    }

    public List<AddressHistory> getHistories() {
        return histories;
    }
}
