package controlador;

import java.io.IOException;
import java.sql.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.entidades.Alimento;
import modelo.dao.AlimentoDAO;

@WebServlet("/AlimentoController")
public class AlimentoController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.ruteador(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.ruteador(req, resp);
    }

    private void ruteador(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String ruta = req.getParameter("ruta");
        if (ruta == null) ruta = "listar";

        switch (ruta) {
            case "listar": this.listar(req, resp); break;
            case "confirmar": this.confirmar(req, resp); break;
            case "eliminar": this.eliminar(req, resp); break;
            case "guardar": this.guardar(req, resp); break;
            
            case "editar": this.editar(req, resp); break;
            case "actualizar": this.actualizar(req, resp); break;
        }
    }

    private void listar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	AlimentoDAO alimentoDAO = new AlimentoDAO();
    	req.setAttribute("lista", alimentoDAO.getAlimentos());
        req.getRequestDispatcher("jsp/listarAlimentos.jsp").forward(req, resp);
    }

    private void confirmar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        AlimentoDAO alimentoDAO = new AlimentoDAO();
        req.setAttribute("alimento", alimentoDAO.getAlimentoById(id));
        req.getRequestDispatcher("jsp/eliminarAlimento.jsp").forward(req, resp);
    }

    private void eliminar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            AlimentoDAO alimentoDAO = new AlimentoDAO();
            boolean ok = alimentoDAO.delete(id);
            if (ok) {
                resp.sendRedirect( req.getContextPath() + "/AlimentoController?ruta=listar");
            } else {
                req.setAttribute("mensajeError", "No se encontró el ID");
                req.getRequestDispatcher("jsp/errorEliminar.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("mensajeError", e.getMessage());
            req.getRequestDispatcher("jsp/errorEliminar.jsp").forward(req, resp);
        }
    }

    private void guardar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Para guardar alimentos jeje");
        String nom = req.getParameter("nombre");
        String cat = req.getParameter("categoria");
        int can = Integer.parseInt(req.getParameter("cantidad"));
        Date fec = Date.valueOf(req.getParameter("fechaCaducidad"));
        
        AlimentoDAO alimentoDAO = new AlimentoDAO();
        int id = alimentoDAO.getAlimentos().size() + 1;
        alimentoDAO.getAlimentos().add(new Alimento(nom, cat, can, fec));

        resp.sendRedirect("AlimentoController?ruta=listar");
    }
    
    private void editar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            AlimentoDAO alimentoDAO = new AlimentoDAO();
            Alimento a = alimentoDAO.getAlimentoById(id);

            if (a == null) {
                req.setAttribute("mensajeError", "No se encontró el alimento con ID: " + id);
                req.getRequestDispatcher("jsp/errorEliminar.jsp").forward(req, resp);
                return;
            }

            req.setAttribute("alimento", a);
            req.getRequestDispatcher("jsp/editarAlimento.jsp").forward(req, resp);

        } catch (Exception e) {
            req.setAttribute("mensajeError", e.getMessage());
            req.getRequestDispatcher("jsp/errorEliminar.jsp").forward(req, resp);
        }
    }

    private void actualizar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
        	AlimentoDAO alimentoDAO = new AlimentoDAO();
            int id = Integer.parseInt(req.getParameter("id"));
            String nom = req.getParameter("nombre");
            String cat = req.getParameter("categoria");
            int can = Integer.parseInt(req.getParameter("cantidad"));
            Date fec = Date.valueOf(req.getParameter("fechaCaducidad"));

            // Validaciones del CU
            if (nom == null || nom.trim().isEmpty()) {
                req.setAttribute("mensajeError", "Nombre es obligatorio");
                req.setAttribute("alimento", alimentoDAO.getAlimentoById(id));
                req.getRequestDispatcher("jsp/editarAlimento.jsp").forward(req, resp);
                return;
            }

            if (can <= 0) {
                req.setAttribute("mensajeError", "Cantidad debe ser mayor a 0");
                req.setAttribute("alimento", alimentoDAO.getAlimentoById(id));
                req.getRequestDispatcher("jsp/editarAlimento.jsp").forward(req, resp);
                return;
            }

            Date hoy = new Date(System.currentTimeMillis());
            if (fec.before(hoy)) {
                req.setAttribute("mensajeError", "Fecha de caducidad debe ser mayor o igual a la fecha actual");
                req.setAttribute("alimento", alimentoDAO.getAlimentoById(id));
                req.getRequestDispatcher("jsp/editarAlimento.jsp").forward(req, resp);
                return;
            }

            boolean ok = alimentoDAO.update(id, nom.trim(), cat, can, fec);

            if (ok) {
                resp.sendRedirect(req.getContextPath() + "/AlimentoController?ruta=listar");
            } else {
                req.setAttribute("mensajeError", "No se encontró el ID");
                req.getRequestDispatcher("jsp/errorEliminar.jsp").forward(req, resp);
            }

        } catch (Exception e) {
            req.setAttribute("mensajeError", e.getMessage());
            req.getRequestDispatcher("jsp/errorEliminar.jsp").forward(req, resp);
        }
    }

}