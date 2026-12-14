package model;
import java.util.List;
import java.util.ArrayList;
public class bookRepository {
    private static final List<bookList> BOOKLIST = new ArrayList<>(List.of(
        new bookList(1, "혼자 공부하는자바" , "신용권" , "한빛미디어" , 28000),
        new bookList(2, "이것이 자바다", "신용권,임경균", "한빛미디어", 36000),
        new bookList(3, "JSP 2.3 웹 프로그래밍", "최범균", "가메출판사", 27000),
        new bookList(4, "스프링 부트 3 백엔드 개발자 되기" , "신선영" , "골든래빗" , 30000),
        new bookList(5, "혼자 공부하는 SQL" , "우재남" , "한빛미디어" , 24000))
    );
    
    private bookRepository(){}
    private static int nextId = 6;
    public static bookList findById(int id)
    {
        for(bookList p : BOOKLIST)
        {
            if(p.getBookNumber() == id)
            {
                return p;
            }
        }
        return null;
    }
    public static List<bookList> findAll()
    {
        return BOOKLIST;
    }
    public static void add(bookList book)
    {
        BOOKLIST.add(book);
    }
    public static int getNextId() {return nextId++;}
}
