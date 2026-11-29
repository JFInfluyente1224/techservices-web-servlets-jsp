<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.Date" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestión de Órdenes - TechServices JSP</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
    <header class="navbar">
        <div class="brand">TechServices <span>SOA Web</span></div>
        <nav>
            <a href="index.html">Inicio</a>
            <a href="OrdenServicioServlet?accion=listar" class="active">Panel de Órdenes (JSP)</a>
        </nav>
    </header>

    <main class="container">
        <!-- Mensaje dinámico recibido por parámetro GET -->
        <c:if test="${not empty param.mensaje}">
            <div class="alert-success">
                <strong>Notificación del Sistema:</strong> <c:out value="${param.mensaje}" />
            </div>
        </c:if>

        <!-- Formulario HTML con método GET para filtrar parámetros por URL -->
        <section class="card">
            <div class="header-flex">
                <h2>Listado de Órdenes de Servicio (Renderizado Dinámico JSP)</h2>
                <form action="OrdenServicioServlet" method="GET" class="filter-form">
                    <input type="hidden" name="accion" value="listar">
                    <label for="estadoFiltro">Filtrar por Estado (GET):</label>
                    <select name="estado" id="estadoFiltro">
                        <option value="TODOS" ${estadoSeleccionado == 'TODOS' ? 'selected' : ''}>Todos los estados</option>
                        <option value="PENDIENTE" ${estadoSeleccionado == 'PENDIENTE' ? 'selected' : ''}>PENDIENTE</option>
                        <option value="EN PROCESO" ${estadoSeleccionado == 'EN PROCESO' ? 'selected' : ''}>EN PROCESO</option>
                        <option value="FINALIZADO" ${estadoSeleccionado == 'FINALIZADO' ? 'selected' : ''}>FINALIZADO</option>
                    </select>
                    <button type="submit" class="btn btn-secondary">Filtrar</button>
                </form>
            </div>

            <div class="table-responsive">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Código</th>
                            <th>Cliente</th>
                            <th>Servicio Solicitado</th>
                            <th>Técnico</th>
                            <th>Estado</th>
                            <th>Valor Estimado</th>
                            <th>Acciones (GET)</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="orden" items="${listaOrdenes}">
                            <tr>
                                <td>${orden.idOrden}</td>
                                <td><strong>${orden.codigoOrden}</strong></td>
                                <td>${orden.clienteNombre}</td>
                                <td>${orden.servicioSolicitado}</td>
                                <td>${orden.tecnicoAsignado}</td>
                                <td>
                                    <span class="badge ${orden.estado == 'FINALIZADO' ? 'badge-success' : (orden.estado == 'EN PROCESO' ? 'badge-warning' : 'badge-info')}">
                                        ${orden.estado}
                                    </span>
                                </td>
                                <td>$${orden.valorEstimado}</td>
                                <td class="table-actions">
                                    <a href="OrdenServicioServlet?accion=editar&id=${orden.idOrden}" class="btn-sm btn-edit">Editar</a>
                                    <a href="OrdenServicioServlet?accion=eliminar&id=${orden.idOrden}"
                                       onclick="return confirm('¿Desea eliminar la orden ${orden.codigoOrden}?');"
                                       class="btn-sm btn-delete">Eliminar</a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty listaOrdenes}">
                            <tr>
                                <td colspan="8" style="text-align:center;">No se encontraron órdenes de servicio registradas.</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </section>

        <!-- Formulario HTML con método POST para registrar nueva orden desde JSP -->
        <section class="card">
            <h2>Nueva Orden de Servicio (Formulario HTML &rarr; Servlet POST)</h2>
            <form action="OrdenServicioServlet" method="POST" class="form-grid">
                <input type="hidden" name="accion" value="insertar">

                <div class="form-group">
                    <label>Código de Orden *</label>
                    <input type="text" name="codigoOrden" placeholder="ORD-2026-005" required>
                </div>
                <div class="form-group">
                    <label>Cliente Corporativo *</label>
                    <input type="text" name="clienteNombre" placeholder="Nombre del cliente" required>
                </div>
                <div class="form-group">
                    <label>Servicio Solicitado *</label>
                    <input type="text" name="servicioSolicitado" placeholder="Ej. Soporte Base de Datos" required>
                </div>
                <div class="form-group">
                    <label>Técnico Asignado *</label>
                    <input type="text" name="tecnicoAsignado" value="Juan Felipe Castañeda" required>
                </div>
                <div class="form-group">
                    <label>Estado *</label>
                    <select name="estado">
                        <option value="PENDIENTE">PENDIENTE</option>
                        <option value="EN PROCESO">EN PROCESO</option>
                        <option value="FINALIZADO">FINALIZADO</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Valor Estimado (COP) *</label>
                    <input type="number" step="0.01" name="valorEstimado" placeholder="400000.00" required>
                </div>
                <div class="form-actions full-width">
                    <button type="submit" class="btn btn-primary">Guardar Orden (POST)</button>
                </div>
            </form>
        </section>

        <footer class="footer-info">
            <!-- Expresión JSP mostrando fecha y hora del servidor -->
            Consulta generada en servidor Java EE: <%= new Date() %> | Aprendiz: Juan Felipe Castañeda Cortes
        </footer>
    </main>
</body>
</html>
