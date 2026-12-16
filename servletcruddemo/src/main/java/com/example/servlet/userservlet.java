package com.example.servlet;

import java.io.IOException;
import java.util.List;

import com.example.model.user;
import com.example.userService.userService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/users")
public class userservlet extends HttpServlet {
userService userService=new userService();
  @Override 
  public void doPost(HttpServletRequest req, HttpServletResponse res)throws IOException{
    int id=Integer.parseInt(req.getParameter("id"));
    String name=req.getParameter("name");
    String email=req.getParameter("email");
    String mobile=req.getParameter("mobile");
    if(id==0 || name==null || email==null || mobile==null){
        res.setStatus(400);
        res.setContentType("application/json");
        res.getWriter().write(
            "{\n"
            + "\"message\":\"Invalid user data\"\n"
            +"}\n"
        );
    }
    user user=new user(id,name,email,mobile);
    user userresp=userService.createUser(user);
    res.setStatus(201);
    res.setContentType("application/json");
    res.getWriter().write(
       "{\n"+
       "\"message\":\"User created successfully\"\n"
       +"}\n"

    );
  }
  @Override
public void doDelete(HttpServletRequest req,HttpServletResponse res) throws IOException{
  String s;
 int id=Integer.parseInt(req.getParameter("id"));
 if(id!=0)
  s=userService.deleteUserById(id);
 res.setStatus(200);
 res.setContentType("application/json");
 if(id==0)
  res.getWriter().write(
       "{\n"+
       "\"message\":\"Invalid request\"\n"
       +"}\n"

    );
 res.getWriter().write(
       "{\n"+
       "\"message\":\"User deleted successfully\"\n"
       +"}\n"

    );
    }
    
  @Override
public void doPut(HttpServletRequest req, HttpServletResponse res)throws IOException{
  int id=Integer.parseInt(req.getParameter("id"));
  String name=req.getParameter("name");
  String email=req.getParameter("email");
  String mobile=req.getParameter("mobile");
  String s;
  if(id==0 || name==null || email==null || mobile==null){
    res.setStatus(400);
    res.setContentType("application/json");
    res.getWriter().write(
        "{\n"
        + "\"message\":\"Invalid user data\"\n"
        +"}"
    );}
  user user=new user(id,name,email,mobile);
  s=userService.updateUser(user);
  res.setStatus(200);
  res.setContentType("application/json");
  res.getWriter().write(
       "{\n"+
       "\"message\":"+"\""+s+"\"\n"
       +"}\n"

    );

}@Override
  public void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException{
 String idparam=req.getParameter("id");
    if(idparam==null)
    {
       List<user> userList=userService.getAll();
        res.setStatus(200);
        res.setContentType("application/json");
        res.getWriter().write(usersToJson(userList));
    }
    else
    {
        int id=Integer.parseInt(idparam);
        user user=userService.getUserById(id);
        if(user==null)
          {  res.setStatus(404);
        res.setContentType("application/json");
          }
          else
          {
            res.setStatus(200);
            res.setContentType("application/json");
            res.getWriter().write(
               userToJson(user)
            );
          }
      
    }
  }
  private String userToJson(user user){
    return  "{\n"+
                "\"id\":\""+user.getId()+"\"+\n"
                +"\"name\":\""+user.getName()+"\"+\n"
                +"\"email\":\""+user.getEmail()+"\"+\n"
                +"\"mobile\":\""+user.getMobile()+"\"+\n"
                +"}\n";
  }
  private String usersToJson(List<user> userList){
    StringBuilder sb=new StringBuilder();
    sb.append("[\n");
    for(int i=0;i<userList.size();i++){
        sb.append(userToJson(userList.get(i)));
        if(i!=userList.size()-1)
        sb.append(",\n");
    }
    sb.append("]");
    return sb.toString();
  }

}
