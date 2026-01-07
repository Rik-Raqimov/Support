package az.edu.itbrains.Aptekk.controller;

import az.edu.itbrains.Aptekk.dtos.cure.CureFeaturedDto;
import az.edu.itbrains.Aptekk.services.CureService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/")
public class HomeController {
    private final CureService cureService;
        @GetMapping
        public String index(Model model){
            List<CureFeaturedDto> cureFeaturedDto = cureService.getPopularProducts();
            model.addAttribute("products", cureFeaturedDto);
            return "index.html";
    }

}
