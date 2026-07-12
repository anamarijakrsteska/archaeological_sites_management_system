package mk.ukim.finki.wp.jan2025g1.service.impl;

import lombok.AllArgsConstructor;
import mk.ukim.finki.wp.jan2025g1.model.ArchaeologicalSite;
import mk.ukim.finki.wp.jan2025g1.model.HistoricalPeriod;
import mk.ukim.finki.wp.jan2025g1.model.SiteLocation;
import mk.ukim.finki.wp.jan2025g1.model.exceptions.InvalidArchaeologicalSiteIdException;
import mk.ukim.finki.wp.jan2025g1.repository.ArchaeologicalSiteRepository;
import mk.ukim.finki.wp.jan2025g1.service.ArchaeologicalSiteService;
import mk.ukim.finki.wp.jan2025g1.service.SiteLocationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.List;
import static mk.ukim.finki.wp.jan2025g1.service.FieldFilterSpecification.*;

@Service
@AllArgsConstructor
public class ArchaeologicalSiteServiceImpl implements ArchaeologicalSiteService {

    final private ArchaeologicalSiteRepository archaeologicalSiteRepository;
    private final SiteLocationService siteLocationService;

    @Override
    public List<ArchaeologicalSite> listAll() {
        return archaeologicalSiteRepository.findAll();
    }

    @Override
    public ArchaeologicalSite findById(Long id) {
        return archaeologicalSiteRepository.findById(id).orElseThrow(() -> new InvalidArchaeologicalSiteIdException(id));
    }

    @Override
    public ArchaeologicalSite create(String name, Double areaSize, Double rating, HistoricalPeriod period, Long locationId) {
        SiteLocation location = siteLocationService.findById(locationId);
        return archaeologicalSiteRepository.save(new ArchaeologicalSite(name, areaSize, rating, period, location));
    }

    @Override
    public ArchaeologicalSite update(Long id, String name, Double areaSize, Double rating, HistoricalPeriod period, Long locationId) {
        SiteLocation location = siteLocationService.findById(locationId);
        ArchaeologicalSite site = findById(id);

        site.setName(name);
        site.setAreaSize(areaSize);
        site.setRating(rating);
        site.setPeriod(period);
        site.setLocation(location);
        return archaeologicalSiteRepository.save(site);
    }

    @Override
    public ArchaeologicalSite delete(Long id) {
        ArchaeologicalSite site = findById(id);
        archaeologicalSiteRepository.deleteById(id);
        return site;
    }

    @Override
    public ArchaeologicalSite close(Long id) {
        ArchaeologicalSite site = findById(id);
        site.setClosed(true);
        return archaeologicalSiteRepository.save(site);
    }

    @Override
    public Page<ArchaeologicalSite> findPage(String name, Double areaSize, Double rating, HistoricalPeriod period, Long locationId, int pageNum, int pageSize) {
        Specification<ArchaeologicalSite> specification = Specification.allOf( //This creates one object that will contain all filtering conditions.
                filterContainsText(ArchaeologicalSite.class, "name", name),
                greaterThan(ArchaeologicalSite.class, "areaSize", areaSize),
                greaterThan(ArchaeologicalSite.class, "rating", rating),
                filterEqualsV(ArchaeologicalSite.class, "period", period),
                filterEquals(ArchaeologicalSite.class, "location.id", locationId)
        ); //This method receives all the filter values from the controller.
           // If the user leaves some fields empty, those values are simply null, and Spring ignores it.

        return archaeologicalSiteRepository.findAll(
                specification,
                PageRequest.of(pageNum, pageSize) //Pagination
        );
    }
}
