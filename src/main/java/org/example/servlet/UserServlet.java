import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.User;
import org.example.UserService.UserService;

import javax.lang.model.type.TypeMirror;
import java.io.IOException;
import java.util.List;


@WebServlet("/users")  //incoming req comes here endpond and all handle it HTTP incoming reqests,
public class UserServlet extends HttpServlet { //httpservlet provide this methods, auto req handle this method
    //auto obj create UserServlet by Tomcat, just war file deploay on Tomcat


    //userServlet make new user and tell UserService to store data
    private UserService userService = new UserService(); //tight coupling


    @Override
    public void doPost(HttpServletRequest Request,
                      HttpServletResponse  Response) throws IOException  {

        Integer id =Integer.parseInt( Request.getParameter("id"));
        String name = Request.getParameter("name");
        String email = Request.getParameter("email");
        String mobile = Request.getParameter("mobile");

        if(id==null||name==null||
                email==null||mobile==null){

                Response.setStatus(404);
                Response.setContentType("application/json");
                Response.getWriter().write(
                        "{\n" +
                                "    \"message\" : \"Some filed are missing \"\n" +
                                "}"
                        //need to  send json &  parse manully json in string form
                        //in spirngboot jar jakson easyly object conver to json
                );
            }
        User user = new User(id,email,name,mobile);//store this user in db
        User createdUser = userService.createUser(user); //createUser in service

        Response.setStatus(201);
        Response.setContentType("application/json");
        Response.getWriter().write(
                "{\n" +
                        "    \"message\" : \"User Added Suceessfully\"\n" +
                        "}"
        );

    }

    public void doGet(HttpServletRequest Request,
                      HttpServletResponse  Response) throws IOException {

        String idParam = Request.getParameter("id");
        String name = Request.getParameter("name");
        String email = Request.getParameter("email");
        String mobile = Request.getParameter("mobile");

        if(idParam==null||name==null||email==null||mobile==null){
            List<User> users = userService.getAllUsers();
            //return users;
        }
        Integer id = Integer.parseInt(idParam);
        User userResp = userService.getUserById(id);
        if(userResp==null){

            Response.setStatus(404);
            Response.setContentType("application/json");
        }
        //ok 200
        if(idParam==null){
            List<User> users = userService.getAllUsers();
            Response.setStatus(200);
            Response.setContentType("application/json");
            Response.getWriter().write(usersToJson(users));
        }
        id = Integer.parseInt(idParam);

        userResp = userService.getUserById(id);


    }
    public void doPut(HttpServletRequest Request,
                      HttpServletResponse  Response){

    }
    public void doDelete(HttpServletRequest Request,
                         HttpServletResponse  Response){

    }

    private String userToJson(User user){
        return "{\n" +
                "    \"id\" : " + user.getId()+",\n" +
                "    \"name\" : " +user.getName()+ ",\n" +
                "    \"email\" : " +user.getEmail()+",\n" +
                "    \"mobile\" : " + user.getMobile() +",\n" +
                "}";

    }
}

    private String usersToJson(List<User> users) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (int i = 0; i < users.size(); i++) {
            sb.append(usersToJson((List<User>) users.get(i)));
        }
        if (users.size() > 0) {
            sb.append("]");
        }
            sb.append("]");
            return sb.toString();
    }


void main() { 
}


//in that all void means not return anything only http servlet response vlaues filled.
