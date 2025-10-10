package backend.parcial.repositories;

import backend.parcial.entities.LegoSets;

public class LegoSetsRepository extends Repository<LegoSets, Integer> {

    public LegoSetsRepository() {
        super();
    }

    @Override
    protected Class<LegoSets> getEntityClass() {
        return LegoSets.class;
    }

    public LegoSets findByName(String name) {
        return this.manager
                .createQuery("SELECT l FROM LegoSets l WHERE l.setName = :name", LegoSets.class)
                .setParameter("name", name)
                .getSingleResult();
    }
    
}
