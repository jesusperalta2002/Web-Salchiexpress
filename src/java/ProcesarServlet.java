

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProcesarServlet", urlPatterns = {"/ProcesarServlet"})
public class ProcesarServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Obtenemos TODOS los datos del formulario
        String nombre = request.getParameter("campoNombre");
        String email = request.getParameter("campoEmail");
        String celular = request.getParameter("campoCelular");
        String password = request.getParameter("campoPassword");
        String confirmPassword = request.getParameter("campoConfirmPassword");
        
        // 2. Lógica de validación: Verificar que las contraseñas coincidan
        if (password != null && password.equals(confirmPassword)) {
            // Si las contraseñas coinciden, preparamos un mensaje de éxito
            // y enviamos los datos al JSP de éxito.
            
            // Guardamos los datos en atributos para mostrarlos en el JSP
            request.setAttribute("attrNombre", nombre);
            request.setAttribute("attrEmail", email);
            request.setAttribute("attrCelular", celular);
            
            // Redirigimos a una página de éxito
            request.getRequestDispatcher("exito.jsp").forward(request, response);
            
        } else {
            // Si las contraseñas NO coinciden, preparamos un mensaje de error
            // y lo enviamos a una página de error.
            
            String mensajeError = "Las contraseñas no coinciden. Por favor, inténtalo de nuevo.";
            request.setAttribute("attrError", mensajeError);
            
            // Redirigimos a una página de error
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}