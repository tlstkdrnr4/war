import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet(urlPatterns = {"/easy-join" , "/join/form"})
public class EasyJoinServlet extends HttpServlet{
    
    @Override
    protected void doGet(HttpServletRequest request , HttpServletResponse response)throws ServletException, IOException
    {
        request.getRequestDispatcher("/WEB-INF/views/easyJoinForm.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException , IOException
    {
        request.setCharacterEncoding("UTF-8");
        String name = request.getParameter("userName");
        String email = request.getParameter("userEmail");
        String errMsg = null;
        if(name == null && email == null)
        {
            name = "";
            email = "";
            name.trim();
            email.trim();
        }
        if(name.isBlank())
        {
            errMsg = "이름을 입력하세요";
        }
        else
        {
            name = "";
        }
        
        if(email == null && !email.contains("@"))
        {
            errMsg = "올바른 이메일을 입력하세요";
        }
        else
        {
            email = "";
        }
        if(errMsg == null)
        {
           request.setAttribute("name" , name);
           request.setAttribute("email" , email);
           request.setAttribute("errMsg", errMsg);
           request.getRequestDispatcher("/WEB-INF/views/easyJoinResult.jsp").forward(request, response);
           return;
        }
        else
        {   
            request.setAttribute("name" , name);
            request.setAttribute("email" , email);
            request.getRequestDispatcher("/WEB-INF/views/easyJoinResult.jsp").forward(request, response);
        }

    }
}
