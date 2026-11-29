package com.techservices.web.controller;

import com.techservices.web.dao.OrdenServicioDAO;
import com.techservices.web.model.OrdenServicio;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * Servlet controlador principal del módulo web de TechServices.
 * Procesa peticiones HTTP GET (consultas, filtros por URL, precarga de edición y eliminación)
 * y peticiones HTTP POST (formularios HTML de creación y actualización de órdenes).
 * 
 * @author Juan Felipe Castañeda Cortes
 */
@WebServlet(name = "OrdenServicioServlet", urlPatterns = {"/OrdenServicioServlet"})
public class OrdenServicioServlet extends HttpServlet {

    private final OrdenServicioDAO ordenDAO = new OrdenServicioDAO();

    /**
     * Método GET: Atiende parámetros enviados por URL (?accion=listar|editar|eliminar&estado=...).
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        if (accion == null || accion.isEmpty()) {
            accion = "listar";
        }

        switch (accion) {
            case "editar":
                int idEditar = Integer.parseInt(request.getParameter("id"));
                OrdenServicio ordenEditar = ordenDAO.buscarPorId(idEditar);
                request.setAttribute("ordenEditar", ordenEditar);
                request.getRequestDispatcher("editar_orden.jsp").forward(request, response);
                break;

            case "eliminar":
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                boolean eliminado = ordenDAO.eliminarOrden(idEliminar);
                String msgDel = eliminado ? "Orden eliminada correctamente (vía GET)." : "No se pudo eliminar la orden.";
                response.sendRedirect("OrdenServicioServlet?accion=listar&mensaje=" + java.net.URLEncoder.encode(msgDel, "UTF-8"));
                break;

            case "listar":
            default:
                String filtroEstado = request.getParameter("estado");
                List<OrdenServicio> listaOrdenes = ordenDAO.listarOrdenes(filtroEstado);
                request.setAttribute("listaOrdenes", listaOrdenes);
                request.setAttribute("estadoSeleccionado", filtroEstado != null ? filtroEstado : "TODOS");
                request.getRequestDispatcher("ordenes.jsp").forward(request, response);
                break;
        }
    }

    /**
     * Método POST: Procesa los datos enviados desde formularios HTML (registro y actualización).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        String codigoOrden = request.getParameter("codigoOrden");
        String clienteNombre = request.getParameter("clienteNombre");
        String servicioSolicitado = request.getParameter("servicioSolicitado");
        String tecnicoAsignado = request.getParameter("tecnicoAsignado");
        String estado = request.getParameter("estado");
        BigDecimal valorEstimado = new BigDecimal(request.getParameter("valorEstimado"));

        if ("actualizar".equalsIgnoreCase(accion)) {
            int idOrden = Integer.parseInt(request.getParameter("idOrden"));
            OrdenServicio ordenActualizada = new OrdenServicio(
                idOrden, codigoOrden, clienteNombre, servicioSolicitado, tecnicoAsignado, estado, valorEstimado, null
            );
            boolean ok = ordenDAO.actualizarOrden(ordenActualizada);
            String msg = ok ? "Orden actualizada exitosamente (vía POST)." : "Error al actualizar la orden.";
            response.sendRedirect("OrdenServicioServlet?accion=listar&mensaje=" + java.net.URLEncoder.encode(msg, "UTF-8"));
        } else {
            // Acción por defecto: insertar nueva orden vía POST
            OrdenServicio nuevaOrden = new OrdenServicio(
                codigoOrden, clienteNombre, servicioSolicitado, tecnicoAsignado, estado, valorEstimado
            );
            boolean ok = ordenDAO.insertarOrden(nuevaOrden);
            String msg = ok ? "Orden registrada exitosamente en la base de datos (vía POST)." : "Error al registrar la orden.";
            response.sendRedirect("OrdenServicioServlet?accion=listar&mensaje=" + java.net.URLEncoder.encode(msg, "UTF-8"));
        }
    }
}
