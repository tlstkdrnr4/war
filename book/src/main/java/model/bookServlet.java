package model;
import model.bookRepository;
import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/book/List" , "/book/view" , "/book/new"})
public class bookServlet extends HttpServlet{

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException , IOException
    {   
        List<bookList> result = bookRepository.findAll();
        if(request.getServletPath().equals("/book/view"))
        {
            bookList book = null;
            try
            {
                book = bookRepository.findById(Integer.parseInt(request.getParameter("id")));
            }
            catch(NumberFormatException e)
            {
                book = null;
            }
            request.setAttribute("book", book);
            request.getRequestDispatcher("/WEB-INF/book/book.jsp").forward(request, response);
            return;
        }
        if(request.getServletPath().equals("/book/new"))
        {
            request.getRequestDispatcher("/WEB-INF/book/bookForm.jsp").forward(request, response);
        }
        request.setAttribute("result", result);
        request.getRequestDispatcher("/WEB-INF/book/bookList.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException , IOException
    {   
        
        response.setContentType("text/plain; charset=UTF-8");
        String name = request.getParameter("name");
        String author = request.getParameter("author");
        String publisher = request.getParameter("publisher");
        String price = request.getParameter("price");
        String q = request.getParameter("q");
        boolean error = false;
        if(name.isBlank() || name == null || author == null || author.isBlank())
        {
            request.setAttribute("error", "필수 값을 입력해주세요");
            error = true;
        }
        if(price == null || price.isBlank())
        {
            request.setAttribute("number", "가격을 입력해주세요");
            error = true;
        }
        else
        {
        try
        {
            int prices = Integer.parseInt(price);

            if(prices < 0)
            {
                request.setAttribute("number", "0원 이상 입력해주세요");
                error = true;
            }
        }
        catch(NumberFormatException e)
        {
            request.setAttribute("number", "정수 이외의 값은 허용하지 않습니다");
            error = true;
        }
        }   
       
        if(error)
        {   
            request.setAttribute("errors", "검증에 실패했습니다");
            request.getRequestDispatcher("/WEB-INF/book/bookForm.jsp").forward(request, response);
            return;
        }

        if(!error)
        {   
            bookList book = new bookList(
            bookRepository.getNextId(),
            name,
            author,
            publisher,
            Integer.parseInt(price)
            );
            bookRepository.add(book);
            request.setAttribute("errors", "검증에성공했습니다");
            response.sendRedirect(request.getContextPath() + "/book/List");
        }

        

    }
}
