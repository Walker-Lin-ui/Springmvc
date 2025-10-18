package com.xzit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller

public class TeacherController {
    //http://localhost:8080/day7_springmvc_first_war_exploded/delete/12
    //String id=request.getParameter("id")
    @RequestMapping("delete/{id}")
    public String delete(@PathVariable("id") String id){
        System.out.println(id);
        return "get";
    }

    @GetMapping("select/{start}/{end}")
    public String selectByPage(@PathVariable int start,@PathVariable int end){
        System.out.println(start+","+end);
        return "get";
    }




    //如果是查询  使用get提交   进行到
    @RequestMapping(value = "getTest",method = RequestMethod.GET)
    //@GetMapping("getTest")
    public String getTest(){
        return "get";
    }
    //@RequestMapping(value = "postTest",method = RequestMethod.POST)
    @PostMapping("postTest")
    public String postTest(){
        return "get";
    }
}
