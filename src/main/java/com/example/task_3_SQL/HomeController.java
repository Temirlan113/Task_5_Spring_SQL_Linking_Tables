package com.example.task_3_SQL;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final CourseRepository courseRepository;
    private final ApplicationRequestRepository applicationRequestRepository;


    @GetMapping("/")
    public String openHomePage(Model model) {
        model.addAttribute("requests", applicationRequestRepository.findAll());
        return "index";
    }


    @GetMapping("/add-request")
    public String openAddPage(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        return "add-request";
    }


    @PostMapping("/add-request")
    public String addRequest(ApplicationRequest request) {

        request.setHandled(false);
        applicationRequestRepository.save(request);
        return "redirect:/";
    }


    @GetMapping("/edit-request/{id}")
    public String openEditPage(@PathVariable(name = "id") Long id, Model model) {
        ApplicationRequest request = applicationRequestRepository.findById(id).orElse(null);
        if (request != null) {
            model.addAttribute("req", request);
            model.addAttribute("courses", courseRepository.findAll());
            return "edit-request";
        }
        return "redirect:/";
    }

    @PostMapping("/save-request")
    public String saveRequest(ApplicationRequest request) {
        applicationRequestRepository.save(request);
        return "redirect:/details/" + request.getId();

    }


    @PostMapping("/delete-request")
    public String deleteRequest(@RequestParam(name = "id") Long id) {
        applicationRequestRepository.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/details/{id}")
    public String details(@PathVariable(name = "id") Long id, Model model) {
        ApplicationRequest request = applicationRequestRepository.findById(id).orElse(null);
        if (request != null) {
            model.addAttribute("req", request);
            model.addAttribute("courses", courseRepository.findAll());
            return "details";
        }
        return "redirect:/";
        }


        @PostMapping("/update-request")
        public String updateRequest (ApplicationRequest request){
            applicationRequestRepository.save(request);
            return "redirect:/details/" + request.getId();
        }

        @GetMapping("/new-requests")
        public String openNewRequests (Model model){
            model.addAttribute("requests", applicationRequestRepository.findAllByHandled(false));
            return "index";
        }

        @GetMapping("/handled-requests")
        public String openHandledRequests (Model model){
            model.addAttribute("requests", applicationRequestRepository.findAllByHandled(true));
            return "index";
        }

        public void update1Request(@PathVariable Long id){
         applicationRequestRepository.findById(id);

        }
    }
