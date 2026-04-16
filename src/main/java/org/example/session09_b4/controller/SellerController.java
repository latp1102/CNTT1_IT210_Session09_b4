package org.example.session09_b4.controller;

import org.example.session09_b4.DTO.SellerDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/seller")
@SessionAttributes("seller")
public class SellerController {
    @ModelAttribute("seller")
    public SellerDTO createSeller() {
        return new SellerDTO();
    }
    @GetMapping("/step1")
    public String showStep1() {
        return "seller/step1";
    }
    @PostMapping("/step1")
    public String processStep1(@ModelAttribute("seller") SellerDTO seller) {
        return "redirect:/seller/step2";
    }
    @GetMapping("/step2")
    public String showStep2() {
        return "seller/step2";
    }
    @PostMapping("/step2")
    public String processStep2(@ModelAttribute("seller") SellerDTO seller) {
        return "redirect:/seller/step3";
    }
    @PostMapping("/step3")
    public String showStep3(@ModelAttribute("seller") SellerDTO seller, Model model) {
        return "redirect:/seller/step4";
    }
    @PostMapping("/finish")
    public String finish(@ModelAttribute("seller") SellerDTO seller, SessionStatus sessionStatus) {
        System.out.println("Save seller");
        System.out.println("FullName: "+seller.getFullName());
        System.out.println("Email: "+seller.getEmail());
        System.out.println("ShopName: "+seller.getShopName());
        System.out.println("Address: "+seller.getAddress());
        sessionStatus.setComplete();
        return "redirect:/seller/success";
    }
    @GetMapping("/success")
    public String success() {
        return "seller/success";
    }
}
