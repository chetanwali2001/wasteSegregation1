//package com.wasteSegregation.wasteSegregation.controller;
//import java.util.Queue;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//import com.wasteSegregation.wasteSegregation.Entity.Info;
//import com.wasteSegregation.wasteSegregation.service.InfoService;
//
//
//
//@Controller
//@RequestMapping("/data")
//public class WasteSegregationController {
//	
//	@GetMapping
//    public String showLoginPage() {
//        return "login"; // Maps to the login.html template
//    }
//
//    // Process login form submissions
//    @PostMapping("/login")
//    public String processLogin(@RequestParam String username, @RequestParam String password, Model model) {
//        // Validate username and password
//        if ("admin".equals(username) && "admin".equals(password)) {
//            return "redirect:/data/view"; // Redirect to dashboard on success
//        } else {
//            model.addAttribute("error", "Invalid username or password");
//            return "login"; // Reload login page with error message
//        }
//    }
//
//    // Static variables to store data temporarily
//    private static String wetData;
//    private static String dryData;
//    private static String metalData;
//
//    // Endpoint to send values directly via URL query parameters
//    @GetMapping("/send")
//    public String addTemp(@RequestParam String field1, @RequestParam String field2,
//                          @RequestParam String field3) {
//        // Store the values temporarily
//        wetData = field1;
//        dryData = field2;
//        metalData = field3;
//
//        // Redirect to the /view page to display the sent data
//        return "redirect:/data/view";
//    }
//
//    // Endpoint for viewing the latest sent data
//    @GetMapping("/view")
//    public String viewData(Model model) {
//        // Add the latest data to the model to be displayed on the web page
//        model.addAttribute("wet", wetData);
//        model.addAttribute("dry", dryData);
//        model.addAttribute("metal", metalData);
//        return "infoView"; // The name of the HTML template
//    }
//    
//    // Logout endpoint
//    @GetMapping("/logout")
//    public String logout() {
//        return "redirect:/data"; // Redirect to the login page
//    }
//}
//
//

package com.wasteSegregation.wasteSegregation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.wasteSegregation.wasteSegregation.service.InfoService;

@Controller
@RequestMapping("/data")
public class WasteSegregationController {

    @Autowired
    private InfoService infoService;

    // Static variables to temporarily store data (optional for simplicity)
    private static String wetData;
    private static String dryData;
    private static String metalData;

    /**
     * Show the login page.
     * Maps to the login.html template.
     */
    @GetMapping
    public String showLoginPage() {
        return "login"; // Render the login.html template
    }

    /**
     * Process login form submissions.
     * Validates the username and password.
     */
    @PostMapping("/login")
    public String processLogin(@RequestParam String username, @RequestParam String password, Model model) {
        // Simple hardcoded login validation (replace with a proper service for production)
        if ("admin".equals(username) && "admin".equals(password)) {
            return "redirect:/data/view"; // Redirect to the data view page on success
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login"; // Reload the login page with an error message
        }
    }

    /**
     * Endpoint to send values via URL query parameters.
     * Stores the values temporarily and redirects to the view page.
     */
    @GetMapping("/send")
    public String addTemp(@RequestParam String field1, 
                          @RequestParam String field2, 
                          @RequestParam String field3) {
        // Store the values temporarily
        wetData = field1;
        dryData = field2;
        metalData = field3;

        return "redirect:/data/view"; // Redirect to view the data
    }

    /**
     * Endpoint to view the latest sent data.
     * Adds the data to the model to display on the web page.
     */
    @GetMapping("/view")
    public String viewData(Model model) {
        // Add the stored data to the model
        model.addAttribute("wet", wetData);
        model.addAttribute("dry", dryData);
        model.addAttribute("metal", metalData);

        return "infoView"; // Renders infoView.html template
    }

    /**
     * Endpoint to handle user logout.
     * Redirects back to the login page.
     */
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/data"; // Redirect to the login page
    }
}

