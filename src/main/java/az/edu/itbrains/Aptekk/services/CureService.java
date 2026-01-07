package az.edu.itbrains.Aptekk.services;

import az.edu.itbrains.Aptekk.dtos.cure.*;

import java.util.List;

public interface CureService {




    List<CureDetailDto> getCuresList(Long id);

    List<CureStoreDto> getCuresForStore();

    List<CureDashboardDto> getDashboardProduct();

    boolean createCure(CureCreateDto cureCreateDto);

    CureUpdateDto updateCure(Long id);

    boolean saveCure(Long id, CureUpdateDto cureUpdateDto);

    boolean deleteCure(Long id);

    List<CureFeaturedDto> getPopularProducts();
}
