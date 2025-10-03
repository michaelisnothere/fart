package com.example.jdbc.Controller;

import com.example.jdbc.Model.Employee;
import com.example.jdbc.dao.EmployeeDao;
import com.example.jdbc.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeRepository res;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("employees", res.findAll());
//      model.addAttribute("employees", dao.getAll()); //getAll functions returns all employee table data as a list from employedaoimpl
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("employee", new Employee()); //creates new employee object and takes you to add html
        return "add";
    }

    @PostMapping("/add")
    public String save(@ModelAttribute Employee employee) {
        res.save(employee);
//        dao.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model) {
        model.addAttribute("employee", res.findById(id).orElseThrow());
//        model.addAttribute("employee", dao.getById(id));
        return "edit";
    }

    @PostMapping("/edit")
    public String update(@ModelAttribute Employee employee) {
        res.save(employee); //the same as updating
//        dao.update(employee);
        return "redirect:/employees";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        res.deleteById(id);
//        dao.delete(id);
        return "redirect:/employees";
    }
}