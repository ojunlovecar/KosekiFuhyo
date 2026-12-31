package app.kosekifuhyo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/** 附票の検索。今は架空データ。DB化するときはこのクラスを差し替える。 */
public class FuhyoDao {

    private static final List<Fuhyo> DATA = List.of(
            new Fuhyo(1, "架空県見本市一丁目1番", "見本 太郎", List.of(
                    new Person("見本 太郎", LocalDate.of(1980, 4, 1), "男", List.of(
                            new AddressHistory("架空県見本市一丁目1番1号", LocalDate.of(2005, 3, 20)),
                            new AddressHistory("架空県例示町二丁目2番2号", LocalDate.of(2019, 10, 1)))),
                    new Person("見本 花子", LocalDate.of(1982, 7, 15), "女", List.of(
                            new AddressHistory("架空県例示町二丁目2番2号", LocalDate.of(2019, 10, 1)))))),
            new Fuhyo(2, "架空県例示町三丁目3番", "例示 次郎", List.of(
                    new Person("例示 次郎", LocalDate.of(1955, 12, 5), "男", List.of(
                            new AddressHistory("架空県例示町三丁目3番3号", LocalDate.of(1990, 6, 1)))))));

    /** 部分一致で検索する。空の条件は無視し、空白の有無は区別しない。 */
    public List<Fuhyo> search(String honseki, String hittousha) {
        return DATA.stream()
                .filter(f -> contains(f.honseki(), honseki))
                .filter(f -> contains(f.hittousha(), hittousha))
                .toList();
    }

    public Optional<Fuhyo> findById(int id) {
        return DATA.stream().filter(f -> f.id() == id).findFirst();
    }

    private static boolean contains(String value, String keyword) {
        return normalize(value).contains(normalize(keyword));
    }

    private static String normalize(String s) {
        return s == null ? "" : s.replaceAll("[\\s　]", "");
    }
}
