package com.example.task_3_SQL;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;

@Controller
public class HomeController {


    @GetMapping("/")
    public String openHomePage(Model model) {
        model.addAttribute("requests", DBManager.getAllRequests());
        return "index";
    }


    @GetMapping("/add-request")
    public String openAddPage() {
        return "add-request";
    }


    @PostMapping("/add-request")
    public String addRequest(ApplicationRequest request) {

        request.setHandled(false);
        DBManager.addRequest(request);
        return "redirect:/";
    }


    @GetMapping("/edit-request/{id}")
    public String openEditPage(@PathVariable(name = "id") Long id, Model model) {
        ApplicationRequest request = DBManager.getRequest(id);
        if (request != null) {
            model.addAttribute("req", request);
            return "edit-request";
        }
        return "redirect:/";
    }


    @PostMapping("/save-request")
    public String saveRequest(ApplicationRequest request) {
        DBManager.updateRequest(request);
        return "redirect:/details/" + request.getId();

    }


    @PostMapping("/delete-request")
    public String deleteRequest(@RequestParam(name = "id") Long id) {
        DBManager.deleteRequest(id);
        return "redirect:/";
    }

    @GetMapping("/details/{id}")
    public String details(@PathVariable(name = "id") Long id, Model model) {
        ApplicationRequest request = DBManager.getRequest(id);
        if (request != null) {
            model.addAttribute("req", request);
            return "details";
        }
        return "redirect:/";
    }

    @PostMapping("/update-request")
    public String updateRequest(ApplicationRequest request) {
        DBManager.updateRequest(request);
        return "redirect:/details/" + request.getId();
    }

    @GetMapping("/new-requests")
    public String openNewRequests(Model model) {
        ArrayList<ApplicationRequest> all = DBManager.getAllRequests();
        ArrayList<ApplicationRequest> news = new ArrayList<>();

        for (ApplicationRequest r : all) {
            if (!r.isHandled()) {
                news.add(r);
            }
        }
        model.addAttribute("requests", news);
        return "index";
    }

    @GetMapping("/handled-requests")
    public String openHandledRequests(Model model) {
        ArrayList<ApplicationRequest> all = DBManager.getAllRequests();
        ArrayList<ApplicationRequest> handled = new ArrayList<>();

        for (ApplicationRequest r : all) {
            if (r.isHandled()) {
                handled.add(r);
            }
        }

        model.addAttribute("requests", handled);
        return "index";
    }
}