package re.bai3_ss15.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class ProductController {

    @GetMapping("/")
    public String home() {
        return "Welcome to SmartRetail Hub!";
    }

    @GetMapping("/products")
    public List<String> getAllProducts() {
        return Arrays.asList(
                "Laptop Thinkpad",
                "Mouse Logitech",
                "Keyboard Akko"
        );
    }
}
