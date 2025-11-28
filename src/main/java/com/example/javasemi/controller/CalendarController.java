package com.example.javasemi.controller;

import com.example.javasemi.models.Calendar;
import com.example.javasemi.models.Service;
import com.example.javasemi.repository.CalendarRepository;
import com.example.javasemi.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page; // Import Page
import org.springframework.data.domain.Pageable; // Import Pageable
import org.springframework.data.web.PageableDefault; // Import PageableDefault
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/calendar-crud")
public class CalendarController {

    @Autowired
    private CalendarRepository calendarRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    // Display all calendar entries and a form for new entries
    @GetMapping
    public String showCalendarList(Model model, @PageableDefault(size = 20) Pageable pageable) { // Changed size to 20
        Page<Calendar> calendarPage = calendarRepository.findAll(pageable); // Use findAll with Pageable
        model.addAttribute("calendarPage", calendarPage); // Pass the Page object
        model.addAttribute("calendarEntries", calendarPage.getContent()); // Still provide content for iteration
        model.addAttribute("calendar", new Calendar()); // For the add form
        model.addAttribute("services", serviceRepository.findAll()); // For service dropdown
        return "calendar-crud";
    }

    // Handle adding a new calendar entry
    @PostMapping("/add")
    public String addCalendarEntry(@ModelAttribute Calendar calendar, RedirectAttributes ra) {
        calendarRepository.save(calendar);
        ra.addFlashAttribute("message", "Calendar entry added successfully!");
        return "redirect:/calendar-crud";
    }

    // Show form for editing an existing calendar entry
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model, RedirectAttributes ra) {
        Optional<Calendar> calendarOptional = calendarRepository.findById(id);
        if (calendarOptional.isPresent()) {
            model.addAttribute("calendar", calendarOptional.get());
            model.addAttribute("services", serviceRepository.findAll()); // For service dropdown
            return "calendar-edit"; // A separate template for editing
        } else {
            ra.addFlashAttribute("message", "Calendar entry not found!");
            return "redirect:/calendar-crud";
        }
    }

    // Handle updating an existing calendar entry
    @PostMapping("/update")
    public String updateCalendarEntry(@ModelAttribute Calendar calendar, RedirectAttributes ra) {
        calendarRepository.save(calendar); // save will update if ID exists
        ra.addFlashAttribute("message", "Calendar entry updated successfully!");
        return "redirect:/calendar-crud";
    }

    // Handle deleting a calendar entry
    @GetMapping("/delete/{id}")
    public String deleteCalendarEntry(@PathVariable("id") Integer id, RedirectAttributes ra) {
        if (calendarRepository.existsById(id)) {
            calendarRepository.deleteById(id);
            ra.addFlashAttribute("message", "Calendar entry deleted successfully!");
        } else {
            ra.addFlashAttribute("message", "Calendar entry not found!");
        }
        return "redirect:/calendar-crud";
    }
}
