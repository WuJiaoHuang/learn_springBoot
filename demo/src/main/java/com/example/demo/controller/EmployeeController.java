package com.example.demo.controller;


import com.example.demo.common.Result;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Resource
    private EmployeeService employeeService;


    //查询所有数据
    @GetMapping("/selectAll")
    public Result selectAll(){
        List<Employee> list = employeeService.selectAll();
        return Result.success(list);
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id){
        return Result.success(employeeService.selectByID(id));
    }


    @GetMapping("/selectByOne")
    public Result selectOne(@RequestParam Integer id){
        return Result.success(employeeService.selectByID(id));
    }


    @GetMapping("/selectList")
    public Result selectList(Employee employee){
        List<Employee> list = employeeService.selectList(employee);
        return Result.success(list);
    }

    //分页查询的数据
    /*
    * pageNum:当前页码
    * pageSize:每页的个数
    * */
    @GetMapping("/selectPage")
    public Result selectPage(@RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue="10") Integer pageSize){
        return (Result.success(employeeService.selectPage(pageNum,pageSize))) ;

    }


    @PutMapping("/update")
    public Result update(@RequestBody Employee employee){
        employeeService.update(employee);
        return Result.success();
    }

    @PostMapping("/addEmployee")
    public Result add(@RequestBody Employee employee){
        employeeService.add(employee);
        return Result.success();
    }


    @DeleteMapping("delete/{id}")
    public Result delete(@PathVariable Integer id ){
        employeeService.delete(id);
        return Result.success();
    }

}
