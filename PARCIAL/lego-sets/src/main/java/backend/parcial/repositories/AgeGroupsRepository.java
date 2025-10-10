package backend.parcial.repositories;

import backend.parcial.entities.AgeGroups;

public class AgeGroupsRepository extends Repository<AgeGroups, Integer> {

    public AgeGroupsRepository() {
        super();
    }

    @Override
    protected Class<AgeGroups> getEntityClass() {
        return AgeGroups.class;
    }

    public AgeGroups findByCode(String code) {
        return this.manager
                .createQuery("SELECT a FROM AgeGroups a WHERE a.code = :code", AgeGroups.class)
                .setParameter("code", code)
                .getSingleResult();
    }
    
}
