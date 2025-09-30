package com.empresa.controlador;

import com.empresa.dao.EmpleadoDAO;
import com.empresa.modelo.Empleado;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/EmpleadoServlet")
public class EmpleadoServlet extends HttpServlet {

    private EmpleadoDAO empleadoDAO;

    @Override
    public void init() throws ServletException {
       
        this.empleadoDAO = new EmpleadoDAO();
        
        insertarDatosIniciales();
    }

    private void insertarDatosIniciales() {
       

        System.out.println("Verificando y/o insertando datos iniciales...");

        
        if (empleadoDAO.listarEmpleados().isEmpty()) {
            empleadoDAO.insertarEmpleado(new Empleado("Ricardo Palma", "Administración"));
            empleadoDAO.insertarEmpleado(new Empleado("Sofía Vergara", "Producción"));
            empleadoDAO.insertarEmpleado(new Empleado("David Cortés", "Logística"));
            System.out.println("Tres empleados iniciales insertados.");
        } else {
            System.out.println("La tabla ya contiene datos. Omitiendo inserción inicial.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            
            List<Empleado> listaEmpleados = empleadoDAO.listarEmpleados();

            
            request.setAttribute("empleados", listaEmpleados);

            
            request.getRequestDispatcher("lista_empleados.jsp").forward(request, response);

        } catch (Exception e) {
            
            request.setAttribute("error", "Error al procesar la solicitud: " + e.getMessage());
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}

