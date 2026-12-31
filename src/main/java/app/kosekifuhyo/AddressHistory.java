package app.kosekifuhyo;

import java.time.LocalDate;

/** 住所の履歴1件。 */
public record AddressHistory(String address, LocalDate since) {

    public String getAddress() {
        return address;
    }

    public String getSinceText() {
        return DateText.of(since);
    }
}
