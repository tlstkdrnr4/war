package model;

import java.io.IOException;
import java.util.UUID;

import jakarta.servlet.http.Part;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 5 * 1024 * 1024, maxRequestSize = 10 * 1024 * 1024)
@WebServlet("/book/upload")
public class bookCoverForm extends HttpServlet{

    @Override
    protected void doGet(HttpServletRequest request , HttpServletResponse response)throws ServletException , IOException
    {
        request.getRequestDispatcher("/WEB-INF/book/bookCoverForm.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request , HttpServletResponse response)throws ServletException , IOException
    {
        Part part;
        
        try
        {
            part = request.getPart("image");
        }
        catch(IllegalStateException e)
        {
            response.setStatus(HttpServletResponse.SC_REQUEST_ENTITY_TOO_LARGE);
            request.setAttribute("error", "사진 용량은5MB 까지 입니다");
            request.getRequestDispatcher("/WEB-INF/book/bookCoverForm.jsp").forward(request, response);
            return;
        }
        if(part == null || part.getSize() == 0)
        {
            request.setAttribute("error" , "사진을 선택해주세요");
            request.getRequestDispatcher("/WEB-INF/book/bookCoverForm.jsp").forward(request, response);
            return;
        }
        
        String originalName = part.getSubmittedFileName();

        if(originalName == null || originalName.isBlank())
        {
            request.setAttribute("error", "올바른 파일을 선택해주세요");
            request.getRequestDispatcher("/WEB-INF/book/bookCoverForm.jsp").forward(request, response);
            return;
        }
        

        String storedName = UUID.randomUUID().toString();
    }
    
}
