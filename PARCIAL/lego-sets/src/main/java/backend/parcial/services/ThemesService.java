package backend.parcial.services;

import backend.parcial.entities.Themes;
import backend.parcial.repositories.ThemesRepository;
import backend.parcial.services.interfaces.IService;
import java.util.Set;
import java.util.stream.Stream;

public class ThemesService implements IService<Themes, Integer> {

    private final ThemesRepository themesRepository;

    public ThemesService() {
        this.themesRepository = new ThemesRepository();
    }

    @Override
    public void save(Themes entity) {
        this.themesRepository.create(entity);
    }

    @Override
    public void update(Themes entity) {
        this.themesRepository.update(entity);
    }

    @Override
    public Themes delete(Integer id) {
        return this.themesRepository.delete(id);
    }

    @Override
    public Themes findById(Integer id) {
        return this.themesRepository.getById(id);
    }

    @Override
    public Set<Themes> getAll() {
        return this.themesRepository.getAllSet();
    }

    @Override
    public Stream<Themes> getAllStream() {
        return this.themesRepository.getAllStream();
    }

    public Themes findByName(String name) {
        return this.themesRepository.findByName(name);
    }

    @Override
    public Themes getOrCreateByName(String name) {
        Themes theme;
        try {
            theme = this.findByName(name);
        } catch (Exception e) {
            theme = new Themes();
            theme.setName(name);
            this.save(theme);
        }
        return theme;
    }
    
}
