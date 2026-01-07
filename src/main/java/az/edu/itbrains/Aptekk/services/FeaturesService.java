package az.edu.itbrains.Aptekk.services;

import az.edu.itbrains.Aptekk.dtos.feature.FeaturesDto;

import java.util.List;

public interface FeaturesService {
    List<FeaturesDto> getFeaturesList();
}
