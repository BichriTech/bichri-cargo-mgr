package com.bichri.repos;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.bichri.entities.Package;

public interface PackageRepo extends MongoRepository<Package, String> {

    long count();
    Package findByWeightAndCodeClientAndTravelCode(double weight, String codeClient, String travelCode);

}
