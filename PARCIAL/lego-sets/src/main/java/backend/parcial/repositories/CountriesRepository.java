package backend.parcial.repositories;

import backend.parcial.entities.Countries;

public class CountriesRepository extends Repository<Countries, Integer> {

    public CountriesRepository() {
        super();
    }

    @Override
    protected Class<Countries> getEntityClass() {
        return Countries.class;
    }

    public Countries findByCode(String code) {
        return this.manager
                .createQuery("SELECT c FROM Countries c WHERE c.code = :code", Countries.class)
                .setParameter("code", code)
                .getSingleResult();
    }

    public Countries findByName(String name) {
        String jpql = "SELECT c FROM Countries c WHERE c.name = :name";
        return this.manager
            .createQuery(jpql, Countries.class)
            .setParameter("name", name)
            .getResultList()
            .stream()
            .findFirst()
            .orElse(null);
    }

    
}
