package com.airtel.IMS.controller;

import com.airtel.IMS.dao.userDAO;
import com.airtel.IMS.model.Device;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class HomeController {

    // ✅ Better: keep same structure but safe usage
    private final userDAO dao = new userDAO();
    private final DeviceController deviceController = new DeviceController();

   
    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

 
    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            Model model) {

        boolean ok = dao.login(username, password);

        if (ok) {
            return "redirect:/dashboard";
        } else {
            model.addAttribute("error", true);
            return "login";
        }
    }

  
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        List<Device> devices = deviceController.getAllDevices();

        int total = (devices != null) ? devices.size() : 0;

        long active = (devices != null)
                ? devices.stream()
                .filter(d -> "ACTIVE".equalsIgnoreCase(d.getStatus()))
                .count()
                : 0;

        model.addAttribute("totalDevices", total);
        model.addAttribute("activeDevices", active);

        return "dashboard";
    }

  
    @GetMapping("/devices")
    public String devices(Model model) {

        List<Device> list = deviceController.getAllDevices();
        model.addAttribute("devices", list);

        return "devices";
    }

  
    @GetMapping("/addDevice")
    public String addDevice() {
        return "deviceForm";
    }

   
    @PostMapping("/addDevice")
    public String saveDevice(@RequestParam String name,
                             @RequestParam String type,
                             @RequestParam String serial) {

        deviceController.addDevice(name, type, serial);

        return "redirect:/devices";
    }


    @GetMapping("/assignDevice")
    public String assignDevice() {
        return "assignDeviceForm";
    }

   
    @PostMapping("/assignDevice")
    public String assignDeviceSave(@RequestParam int deviceId,
                                   @RequestParam String employee,
                                   @RequestParam String department) {

        deviceController.assignDevice(deviceId, employee, department);

        return "redirect:/devices";
    }
}