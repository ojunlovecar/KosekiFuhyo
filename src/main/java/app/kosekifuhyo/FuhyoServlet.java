package app.kosekifuhyo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;

/** 検索画面と附票表示の振り分け。 */
@WebServlet(urlPatterns = {"", "/search", "/detail"})
public class FuhyoServlet extends HttpServlet {

    private final FuhyoDao dao = new FuhyoDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        if (!"/detail".equals(req.getServletPath())) {
            forward(req, res, "search");
            return;
        }
        Optional<Fuhyo> fuhyo = parseId(req.getParameter("id")).flatMap(dao::findById);
        if (fuhyo.isEmpty()) {
            res.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        req.setAttribute("fuhyo", fuhyo.get());
        forward(req, res, "detail");
    }

    /** 氏名などをURLに残さないよう、検索はPOSTで受ける。 */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String honseki = req.getParameter("honseki");
        String hittousha = req.getParameter("hittousha");
        if (isBlank(honseki) && isBlank(hittousha)) {
            req.setAttribute("error", "本籍か筆頭者のどちらかを入力してください。");
        } else {
            req.setAttribute("results", dao.search(honseki, hittousha));
        }
        forward(req, res, "search");
    }

    private static boolean isBlank(String s) {
        return s == null || s.replaceAll("[\\s　]", "").isEmpty();
    }

    private static Optional<Integer> parseId(String s) {
        try {
            return Optional.of(Integer.valueOf(s));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    private void forward(HttpServletRequest req, HttpServletResponse res, String view)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/" + view + ".jsp").forward(req, res);
    }
}
