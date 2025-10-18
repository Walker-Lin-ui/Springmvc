package com.xzit.controller;

import com.xzit.entity.Users;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

/**
 * 相当于Servlet
 */

@Controller
@RequestMapping("stu")
public class StudentController {
    @RequestMapping("login")
    public String login() {
        return "login";
    }

    @RequestMapping("loginSubmit")
    public String loginSubmit(Users user) {
/*        HttpServletRequest request;
        String name=request.getParameter("name");
        String pwd=request.getParameter("pwd");
        Users users=new Users();
        users.setName(name);
        users.setPwd(pwd);*/
        if ("scott".equals(user.getName()) && "123456".equals(user.getPwd()))
            return "success";
        return "fail";

    }

    @RequestMapping("select")//   /stu/select
    public ModelAndView selectList() {
        List<String> list = new ArrayList<>();
        list.add("AAA");
        list.add("BBB");
        list.add("CCC");
        list.add("DDD");
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("view.jsp");//要跳转的地址
        modelAndView.addObject("list", list);//request.setAttribute("list",list);
        return modelAndView;
    }

    @RequestMapping("view")//   /stu/view
    public String view(HttpServletRequest request) {
        List<String> list = new ArrayList<>();
        list.add("XXX");
        list.add("YYY");
        list.add("GGG");
        list.add("HHH");
        request.setAttribute("list", list);
        return "view";//"view.jsp"
    }

    /*@RequestMapping("stuSave")
    public ModelAndView save() {
        return null;
    }*/
}
