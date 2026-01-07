package az.edu.itbrains.Aptekk.controller.dashboard;

import az.edu.itbrains.Aptekk.dtos.cure.CureCreateDto;
import az.edu.itbrains.Aptekk.dtos.cure.CureDashboardDto;
import az.edu.itbrains.Aptekk.dtos.cure.CureUpdateDto;
import az.edu.itbrains.Aptekk.services.CureService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/dashboard/cure")
public class CureDashboardController {
    private final CureService cureService;
    @GetMapping
    public String cure(Model model){
        List<CureDashboardDto> cureDashboardDto = cureService.getDashboardProduct();
        model.addAttribute("product", cureDashboardDto);
        return "dashboard/cure/cure.html";
    }

    @GetMapping("/create")
    public String create(){
        return "dashboard/cure/create-cure.html";
    }

    @PostMapping("/create")
    public String create(CureCreateDto cureCreateDto){
        boolean result =cureService.createCure(cureCreateDto);
        return "redirect:/dashboard/cure";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model){
        CureUpdateDto cureUpdateDto = cureService.updateCure(id);
        model.addAttribute("cures", cureUpdateDto);
        return "/dashboard/cure/update-cure.html";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, CureUpdateDto cureUpdateDto){
        boolean result = cureService.saveCure(id,cureUpdateDto);
        return "redirect:/dashboard/cure";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        boolean result = cureService.deleteCure(id);
        return "redirect:/dashboard/cure";
    }
}
