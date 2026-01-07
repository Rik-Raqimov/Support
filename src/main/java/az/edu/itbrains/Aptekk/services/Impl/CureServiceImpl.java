package az.edu.itbrains.Aptekk.services.Impl;

import az.edu.itbrains.Aptekk.dtos.cure.*;
import az.edu.itbrains.Aptekk.models.Cure;
import az.edu.itbrains.Aptekk.repository.CureRepository;
import az.edu.itbrains.Aptekk.services.CureService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CureServiceImpl implements CureService {
    private final CureRepository cureRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<CureDetailDto> getCuresList(Long id) {
        return cureRepository.findById(id).stream().map(cure -> modelMapper.map(cure, CureDetailDto.class)).toList();
    }

    @Override
    public List<CureStoreDto> getCuresForStore() {
        return cureRepository.findAll().stream().map(cure -> modelMapper.map(cure, CureStoreDto.class)).toList();
    }

    @Override
    public List<CureDashboardDto> getDashboardProduct() {
        List<Cure> cures = cureRepository.findAll();

        if(cures.isEmpty()){
            return List.of();
        }
        return cures.stream().map(cure -> modelMapper.map(cure, CureDashboardDto.class)).toList();
    }

    @Override
    public boolean createCure(CureCreateDto cureCreateDto) {
        try {
            Cure cure = new Cure();
            cure.setTitle(cureCreateDto.getTitle());
            cure.setDescription(cureCreateDto.getDescription());
            cure.setPrice(cureCreateDto.getPrice());
            cure.setOrderingInformation(cureCreateDto.getOrderingInformation());
            cure.setSpecifications(cureCreateDto.getSpecifications());
            cure.setImageUrl(cureCreateDto.getImageUrl());
            cureRepository.save(cure);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public CureUpdateDto updateCure(Long id) {
        Cure cure = cureRepository.findById(id).orElseThrow();
        return modelMapper.map(cure, CureUpdateDto.class);

    }

    @Override
    public boolean saveCure(Long id, CureUpdateDto cureUpdateDto) {
        try {
            Cure cure = cureRepository.findById(id).orElseThrow();
            modelMapper.map(cureUpdateDto, cure);
            cureRepository.save(cure);
        return true;
        }catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean deleteCure(Long id) {
        try {
            cureRepository.deleteById(id);
            return true;
        } catch (EmptyResultDataAccessException e) {
            return false;
        }
    }

    @Override
    public List<CureFeaturedDto> getPopularProducts() {

        return cureRepository.findTop4ByOrderByIdDesc()
                .stream()
                .map(cureFeaturedDto -> modelMapper.map(cureFeaturedDto, CureFeaturedDto.class)).toList();
    }
}
