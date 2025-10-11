package backend.parcial.services;

import backend.parcial.entities.Countries;
import backend.parcial.repositories.CountriesRepository;
import java.util.stream.Stream;
import java.util.Set;
import backend.parcial.services.interfaces.IService;

public class CountriesService implements IService<Countries, Integer> {

    private final CountriesRepository countriesRepository;

    public CountriesService() {
        this.countriesRepository = new CountriesRepository();
    }
    
    @Override
    public void save(Countries entity) {
        this.countriesRepository.create(entity);
    }

    @Override
    public void update(Countries entity) {
        this.countriesRepository.update(entity);
    }

    @Override
    public Countries delete(Integer id) {
        return this.countriesRepository.delete(id);
    }

    @Override
    public Countries findById(Integer id) {
        return this.countriesRepository.getById(id);
    }

    @Override
    public Set<Countries> getAll() {
        return this.countriesRepository.getAllSet();
    }

    @Override
    public Stream<Countries> getAllStream() {
        return this.countriesRepository.getAllStream();
    }

    public Countries findByCode(String code) {
        return this.countriesRepository.findByCode(code);
    }

    public Countries findByName(String name) {
        return this.countriesRepository.findByName(name);
    }

    @Override
    public Countries getOrCreateByName(String name) {
        Countries countries = countriesRepository.getByName(name);
        if (countries == null) {
            countries = new Countries();
            countries.setName(name);
            countries.setCode(name.substring(0, Math.min(3, name.length())).toUpperCase()); // Generar un código basado en el nombre
            countriesRepository.create(countries);
        }
        return countries;
    }


}