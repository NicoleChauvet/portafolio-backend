package backend.parcial.services;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Set;
import java.util.stream.Stream;

import backend.parcial.entities.LegoSets;
import backend.parcial.repositories.LegoSetsRepository;
import backend.parcial.services.interfaces.IService;

public class LegoSetsService implements IService<LegoSets, Integer> {

    private final LegoSetsRepository legoSetsRepository;
    private final CountriesService countriesService;
    private final ThemesService themesService;
    private final AgeGroupsService ageGroupsService;

    public LegoSetsService() {
        this.legoSetsRepository = new LegoSetsRepository();
        this.countriesService = new CountriesService();
        this.themesService = new ThemesService();
        this.ageGroupsService = new AgeGroupsService();
    }

    @Override
    public void save(LegoSets entity) {
        this.legoSetsRepository.create(entity);
    }

    @Override
    public void update(LegoSets entity) {
        this.legoSetsRepository.update(entity);
    }

    @Override
    public LegoSets delete(Integer id) {
        return this.legoSetsRepository.delete(id);
    }

    @Override
    public LegoSets findById(Integer id) {
        return this.legoSetsRepository.getById(id);
    }

    @Override
    public Set<LegoSets> getAll() {
        return this.legoSetsRepository.getAllSet();
    }

    @Override
    public Stream<LegoSets> getAllStream() {
        return this.legoSetsRepository.getAllStream();
    }

    public LegoSets findByName(String name) {
        return this.legoSetsRepository.findByName(name);
    }

    @Override
    public LegoSets getOrCreateByName(String name) {
        LegoSets legoSet;
        try {
            legoSet = this.findByName(name);
        } catch (Exception e) {
            legoSet = new LegoSets();
            legoSet.setSetName(name);
            this.save(legoSet);
        }
        return legoSet;
    }

    // id, prodId, setName, prodDesc, reviewDifficulty, pieceCount, starRating,
    // listPrice, themeId, ageGroupId, countryId

    public void bulkInsert(File fileToImport) throws IOException {
        Files.lines(Paths.get(fileToImport.toURI())).skip(1). // Saltar la primera línea (encabezados)
                forEach(linea -> {
                    LegoSets legoSet = this.procesarLinea(linea);
                    this.legoSetsRepository.create(legoSet);    
                });
    }

    private LegoSets procesarLinea(String linea) {
        // prodId setName prodDesc reviewDifficulty pieceCount starRating listPrice themeId ageGroupId countryId
        //  0     1      2       3         4         5          6         7        8        9          10
        String[] tokens = linea.split(",");

        LegoSets lego = new LegoSets();

        lego.setProdId(Integer.parseInt(tokens[0]));
        lego.setSetName(tokens[1]);
        lego.setProdDesc(tokens[2]);
        lego.setReviewDifficulty(tokens[3]);
        lego.setPieceCount(Integer.parseInt(tokens[4]));
        lego.setStarRating(Double.parseDouble(tokens[5]));
        lego.setListPrice(Double.parseDouble(tokens[6]));
        var themes = themesService.getOrCreateByName(tokens[7]);
        lego.setTheme(themes);
        var ageGroup = ageGroupsService.getOrCreateByName(tokens[8]);
        lego.setAgeGroup(ageGroup);
        var country = countriesService.getOrCreateByName(tokens[9]);
        lego.setCountry(country);

        return lego;
    }

}
