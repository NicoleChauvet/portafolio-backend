package backend.parcial.services;

import backend.parcial.entities.AgeGroups;
import backend.parcial.repositories.AgeGroupsRepository;
import java.util.stream.Stream;
import java.util.Set;
import backend.parcial.services.interfaces.IService;

public class AgeGroupsService implements IService<AgeGroups, Integer> {

    private final AgeGroupsRepository ageGroupsRepository;

    public AgeGroupsService() {
        this.ageGroupsRepository = new AgeGroupsRepository();
    }

    @Override
    public void save(AgeGroups entity) {
        this.ageGroupsRepository.create(entity);
    }

    @Override
    public void update(AgeGroups entity) {
        this.ageGroupsRepository.update(entity);
    }

    @Override
    public AgeGroups delete(Integer id) {
        return this.ageGroupsRepository.delete(id);
    }

    @Override
    public AgeGroups findById(Integer id) {
        return this.ageGroupsRepository.getById(id);
    }

    @Override
    public Set<AgeGroups> getAll() {
        return this.ageGroupsRepository.getAllSet();
    }

    @Override
    public Stream<AgeGroups> getAllStream() {
        return this.ageGroupsRepository.getAllStream();
    }

    public AgeGroups findByCode(String code) {
        return this.ageGroupsRepository.findByCode(code);
    }

    @Override
    public AgeGroups getOrCreateByName(String code) {
        AgeGroups ageGroup;
        try {
            ageGroup = this.findByCode(code);
        } catch (Exception e) {
            ageGroup = new AgeGroups();
            ageGroup.setCode(code);
            this.save(ageGroup);
        }
        return ageGroup;
    }

}
