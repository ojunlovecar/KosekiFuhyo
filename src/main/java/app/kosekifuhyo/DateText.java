package app.kosekifuhyo;

import java.time.LocalDate;
import java.time.chrono.JapaneseDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/** 日付を和暦で表示する。 */
final class DateText {

    private static final DateTimeFormatter WAREKI =
            DateTimeFormatter.ofPattern("GGGGy年M月d日", Locale.JAPAN);

    private DateText() {
    }

    static String of(LocalDate date) {
        return WAREKI.format(JapaneseDate.from(date)).replaceFirst("^(\\D+)1年", "$1元年");
    }
}
