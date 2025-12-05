package vn.Duc.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import vn.Duc.entity.User;
import vn.Duc.model.UserModel;
import vn.Duc.services.UserService;

@Controller 
@RequestMapping("/")
public class XuLyThongTin {

    @Autowired
    UserService userRepo;
    
    
    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    // ------------------------ LOGIN ------------------------
    @GetMapping("login")
    public String loginForm() {
        return "web/login";
    }

    @PostMapping("login")
    public String login(ModelMap model,
                        @RequestParam("username") String username,
                        @RequestParam("password") String password,
                        HttpSession session) {

        User user = userRepo.findByUsernameAndPassword(username, password);

        if (user == null) {
            model.addAttribute("message", "Sai tên đăng nhập hoặc mật khẩu!");
            return "web/login";
        }

        session.setAttribute("user", user);

        // Nếu là admin → về admin page
        if ( user.isAdmin()) {
            return "redirect:/admin/categories";
        }

        // Ngược lại về trang người dùng
        return "redirect:/home";
    }

    // ------------------------ LOGOUT ------------------------
    @GetMapping("logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    // ------------------------ REGISTER ------------------------
    @GetMapping("register")
    public String registerForm(ModelMap model) {
        model.addAttribute("user", new UserModel());
        return "web/register";
    }

    @PostMapping("register")
    public String register(ModelMap model,
                           @Valid @ModelAttribute("user") UserModel userModel,
                           BindingResult result) {

        if (result.hasErrors()) {
            return "web/register";
        }

        if (userRepo.existsById(userModel.getUsername())) {
            model.addAttribute("message", "Tên đăng nhập đã tồn tại!");
            return "web/register";
        }

        User user = new User();
        BeanUtils.copyProperties(userModel, user);
        user.setAdmin(false);

        userRepo.save(user);

        model.addAttribute("message", "Đăng ký thành công!");
        return "web/login";
    }

    // ------------------------ RESET PASSWORD ------------------------
    @GetMapping("reset")
    public String resetForm() {
        return "web/reset-password";
    }

    @PostMapping("reset")
    public String resetPassword(ModelMap model,
                                @RequestParam("username") String username,
                                @RequestParam("email") String email,
                                @RequestParam("newPassword") String newPassword) {

        User user = userRepo.findByUsernameAndEmail(username, email);

        if (user == null) {
            model.addAttribute("message", "Thông tin không chính xác!");
            return "web/reset-password";
        }

        user.setPassword(newPassword);
        userRepo.save(user);

        model.addAttribute("message", "Đổi mật khẩu thành công!");
        return "web/login";
    }
}
