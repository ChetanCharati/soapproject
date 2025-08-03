package com.example.soapproject.respository;

import io.spring.guides.gs_producing_web_service.Country;
import io.spring.guides.gs_producing_web_service.Currency;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import java.util.HashMap;
import java.util.Map;

@Component
public class CountryRepository {
    private static final Map<String, Country> countriesMap = new HashMap<>();

    @PostConstruct
    public void initData(){
        Country spain = new Country();
        spain.setName("Spain");
        spain.setCapital("Madrid");
        spain.setPopulation(80000);
        spain.setCurrency(Currency.EUR);
        countriesMap.put(spain.getName(), spain);

        Country poland = new Country();
        poland.setName("Poland");
        poland.setCapital("Warsaw");
        poland.setPopulation(50000);
        poland.setCurrency(Currency.PLN);
        countriesMap.put(poland.getName(), poland);

        Country uk = new Country();
        uk.setName("United Kingdom");
        uk.setCapital("London");
        uk.setPopulation(9000000);
        uk.setCurrency(Currency.PLN);
        countriesMap.put(uk.getName(), uk);
    }

    public Country findByCountry(String name){
        Assert.notNull(name, "Country's name should not be null");
        return countriesMap.get(name);
    }
}
