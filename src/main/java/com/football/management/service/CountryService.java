package com.football.management.service;

import com.football.management.dto.CountryDTO;
import com.football.management.entity.Country;
import com.football.management.repository.CountryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CountryService {

    @Autowired
    private CountryRepository countryRepository;

    public List<CountryDTO> getAllCountries(){ //spaces between symbols
        List <Country> countries = countryRepository.findAll();
        List <CountryDTO> countryDTOs = new ArrayList<>();

        for(Country country: countries) { //spaces between symbols
            CountryDTO dto = new CountryDTO();
            dto.setId(country.getId()); // copy properties?
            dto.setName(country.getName());
            countryDTOs.add(dto);
        }

        return countryDTOs;
    }

    public CountryDTO createCountry(CountryDTO countryDTO) {
        Country country = new Country();
        country.setName(countryDTO.getName());

        countryRepository.save(country);

        CountryDTO responseDTO = new CountryDTO();
        responseDTO.setId(country.getId()); // copy properties?
        responseDTO.setName(country.getName());

        return responseDTO;
    }

    // Do you know all 200+ countries of the world? i dont xD... make a new end point to make an external api call to retrieve these
    // countries check api of https://www.geonames.org/... check RestClient
}
