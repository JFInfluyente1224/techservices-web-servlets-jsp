<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Editar Orden - TechServices JSP</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
    <header class="navbar">
        <div class="brand">TechServices <span>SOA Web</span></div>
        <nav>
            <a href="OrdenServicioServlet?accion=listar">&larr; Volver al Listado</a>
        </nav>
    </header>

    <main class="container">
        <section class="card">
            <h2>Actualizar Orden de Servicio #${ordenEditar.idOrden} (JSP + Servlet POST)</h2>
            <form action="OrdenServicioServlet" method="POST" class="form-grid">
                <input type="hidden" name="accion" value="actualizar">
                <input type="hidden" name="idOrden" value="${ordenEditar.idOrden}">

                <div class="form-group">
                    <label>Código de Orden *</label>
                    <input type="text" name="codigoOrden" value="${ordenEditar.codigoOrden}" required>
                </div>

                <div class="form-group">
                    <label>Cliente Corporativo *</label>
                    <input type="text" name="clienteNombre" value="${ordenEditar.clienteNombre}" required>
                </div>

                <div class="form-group">
                    <label>Servicio Solicitado *</label>
                    <input type="text" name="servicioSolicitado" value="${ordenEditar.servicioSolicitado}" required>
                </div>

                <div class="form-group">
                    <label>Técnico Asignado *</label>
                    <input type="text" name="tecnicoAsignado" value="${ordenEditar.tecnicoAsignado}" required>
                </div>

                <div class="form-group">
                    <label>Estado *</label>
                    <select name="estado">
                        <option value="PENDIENTE" ${ordenEditar.estado == 'PENDIENTE' ? 'selected' : ''}>PENDIENTE</option>
                        <option value="EN PROCESO" ${ordenEditar.estado == 'EN PROCESO' ? 'selected' : ''}>EN PROCESO</option>
                        <option value="FINALIZADO" ${ordenEditar.estado == 'FINALIZADO' ? 'selected' : ''}>FINALIZADO</option>
                    </select>
                </div>

                <div class="form-group">
                    <label>Valor Estimado (COP) *</label>
                    <input type="number" step="0.01" name="valorEstimado" value="${ordenEditar.valorEstimado}" required>
                </div>

                <div class="form-actions full-width">
                    <button type="submit" class="btn btn-primary">Guardar Cambios (POST)</button>
                    <a href="OrdenServicioServlet?accion=listar" class="btn btn-secondary">Cancelar</a>
                </div>
            </form>
        </section>
    </main>
</body>
</html>
