package com.crm.controller;


import com.crm.dao.IRegisterDao;
import com.crm.models.CustomerBean;
import com.crm.service.EmailService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    @Autowired
    EmailService emailService;

    @Autowired
    IRegisterDao registerDao;

    //http://localhost:2024/crm/index
    @GetMapping("/index")
    public String getIndexPage() {
        return "index";
    }

    @GetMapping("/register")
    public String getRegisterPage(Model model) {

        CustomerBean customerBean = new CustomerBean();
        model.addAttribute("custBean", customerBean);
        return "register";
    }

    @PostMapping("/save")
    public String registerCustomer(@Valid @ModelAttribute("custBean") CustomerBean customerBean, BindingResult result, Model model, HttpServletRequest request) {

        if (result.hasErrors()) {
            return "register";
        } else {
            boolean flag = registerDao.saveCustomer(customerBean);
            if (!flag) {
                model.addAttribute("message", "A customer has already registered with given mail id, try with another");
                return "register";
            } else {
                String name = customerBean.getFirstName() + " " + customerBean.getLastName();
               // emailService.sendEmailToCustomer(customerBean.getEmail(), name);
                return "registrationSuccess";
            }
        }

    }


}
