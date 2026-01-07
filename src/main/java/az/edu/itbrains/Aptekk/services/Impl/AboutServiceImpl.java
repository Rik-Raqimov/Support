package az.edu.itbrains.Aptekk.services.Impl;

import az.edu.itbrains.Aptekk.dtos.about.AboutDto;
import az.edu.itbrains.Aptekk.repository.AboutRepository;
import az.edu.itbrains.Aptekk.services.AboutService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AboutServiceImpl implements AboutService {
    private final AboutRepository aboutRepository;
    private final ModelMapper modelMapper;
    @Override
    public AboutDto getAboutsList() {
        return aboutRepository.findAll().stream()
                .findFirst()
                .map(about -> modelMapper.map(about, AboutDto.class))
                .orElse(new AboutDto());
    }


}
