package com.bichri.repos;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.bichri.entities.Package;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface PackageRepo extends MongoRepository<Package, String> {

    long count();
    Package findByWeightAndCodeClientAndTravelCode(double weight, String codeClient, String travelCode);

    @Query("{ 'packageStatus': { $ne: 'CANCEL' } }")
    List<Package> getAllCurrentPackages();

    List<Package> findAllByOrderByReceiveDateDesc();

    Package findByPackageCode(String packageCode);

}
