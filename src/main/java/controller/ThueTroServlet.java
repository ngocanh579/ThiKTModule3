package controller;

import model.ThueTro;
import repository.ThueTroRepository;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/thue-tro")
public class ThueTroServlet extends HttpServlet {
    ThueTroRepository repo = new ThueTroRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        List<ThueTro> list = repo.findAll();
        req.setAttribute("list", list);
        req.getRequestDispatcher("/WEB-INF/view/DanhSach.jsp").forward(req, resp);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("create".equals(action)) {
            ThueTro t = new ThueTro();
            t.setTenNguoiThue(req.getParameter("tenNguoiThue"));
            t.setSdt(req.getParameter("sdt"));
            t.setNgayBatDau(LocalDate.parse(req.getParameter("ngayBatDau")));
            t.setHinhThucId(Integer.parseInt(req.getParameter("hinhThucId")));
            t.setGhiChu(req.getParameter("ghiChu"));

            // ==== VALIDATE DỮ LIỆU ====
            String error = null;

            if (t.getTenNguoiThue() == null || !t.getTenNguoiThue().matches("[\\p{L}\\s]{5,50}")) {
                error = "Tên người thuê không hợp lệ (5-50 ký tự, không số, không ký tự đặc biệt)";
            } else if (!t.getSdt().matches("\\d{10}")) {
                error = "Số điện thoại phải là 10 chữ số";
            } else if (t.getNgayBatDau().isBefore(LocalDate.now())) {
                error = "Ngày bắt đầu không được là quá khứ";
            } else if (t.getGhiChu() != null && t.getGhiChu().length() > 200) {
                error = "Ghi chú không quá 200 ký tự";
            } else if (t.getHinhThucId() < 1 || t.getHinhThucId() > 3) {
                error = "Hình thức thanh toán không hợp lệ";
            }

            if (error != null) {
                req.setAttribute("error", error);
                doGet(req, resp);
                return;
            }

            // Thêm mới
            repo.add(t);
            resp.sendRedirect(req.getContextPath() + "/thue-tro");

        } else if ("delete".equals(action)) {
            String[] idsParam = req.getParameterValues("ids");
            if (idsParam != null) {
                List<Integer> ids = Arrays.stream(idsParam)
                        .map(Integer::parseInt)
                        .collect(Collectors.toList()); // Java 8
                repo.deleteByIds(ids);
            }
            resp.sendRedirect(req.getContextPath() + "/thue-tro");
        }
    }
}

