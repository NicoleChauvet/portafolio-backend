package backend.parcial.repositories;

import backend.parcial.entities.Themes;

public class ThemesRepository extends Repository<Themes, Integer> {

    public ThemesRepository() {
        super();
    }

    @Override
    protected Class<Themes> getEntityClass() {
        return Themes.class;
    }

    public Themes findByName(String name) {
        return this.manager
                .createQuery("SELECT t FROM Themes t WHERE t.name = :name", Themes.class)
                .setParameter("name", name)
                .getSingleResult();
    }
    
}
