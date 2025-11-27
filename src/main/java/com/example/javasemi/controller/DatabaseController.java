package com.example.javasemi.controller;

import com.example.javasemi.models.Calendar;
import com.example.javasemi.models.Resdems;
import com.example.javasemi.models.Service;
import com.example.javasemi.models.User;
import com.example.javasemi.repository.CalendarRepository;
import com.example.javasemi.repository.ResdemsRepository;
import com.example.javasemi.repository.ServiceRepository;
import com.example.javasemi.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/database")
public class DatabaseController {

    private final UserRepository userRepository;
    private final CalendarRepository calendarRepository;
    private final ResdemsRepository resdemsRepository;
    private final ServiceRepository serviceRepository;

    public DatabaseController(UserRepository userRepository, CalendarRepository calendarRepository, ResdemsRepository resdemsRepository, ServiceRepository serviceRepository) {
        this.userRepository = userRepository;
        this.calendarRepository = calendarRepository;
        this.resdemsRepository = resdemsRepository;
        this.serviceRepository = serviceRepository;
    }

    // New method to handle the main /database endpoint
    @GetMapping
    public String showDatabaseDashboard(Model model) {
        List<User> users = userRepository.findAll();
        List<Calendar> calendarEntries = calendarRepository.findAll();
        List<Resdems> resdemsEntries = resdemsRepository.findAll();
        List<Service> serviceEntries = serviceRepository.findAll();

        model.addAttribute("users", users);
        model.addAttribute("calendarEntries", calendarEntries);
        model.addAttribute("demandsEntries", resdemsEntries);
        model.addAttribute("serviceEntries", serviceEntries);

        return "database"; // This will map to src/main/resources/templates/database.html
    }

    // The existing methods can remain for direct access or future API use,
    // but they won't be directly linked from the main nav anymore.
    @GetMapping("/users")
    public String showUsers(Model model) {
        List<User> users = userRepository.findAll();
        model.addAttribute("users", users);
        return "database/users";
    }

    @GetMapping("/calendar")
    public String showCalendar(Model model) {
        List<Calendar> calendarEntries = calendarRepository.findAll();
        model.addAttribute("calendarEntries", calendarEntries);
        return "database/calendar";
    }

    @GetMapping("/demands")
    public String showDemands(Model model) {
        List<Resdems> resdemsEntries = resdemsRepository.findAll();
        model.addAttribute("demandsEntries", resdemsEntries);
        return "database/demands";
    }

    @GetMapping("/services")
    public String showServices(Model model) {
        List<Service> serviceEntries = serviceRepository.findAll();
        model.addAttribute("serviceEntries", serviceEntries);
        return "database/services";
    }
}