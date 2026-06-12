package com.bichri.services;

import com.bichri.dtos.ProviderDto;
import com.bichri.entities.Provider;
import com.bichri.exceptions.ProviderAPIException;
import com.bichri.mappers.ProviderMapper;
import com.bichri.repos.ProviderListRepo;
import com.bichri.repos.ProviderRepo;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Service
@Transactional
public class ProviderServiceImpl implements ProviderService {

    private final ProviderRepo  providerRepo;
    private final ProviderMapper providerMapper;
    private final ProviderListRepo providerListRepo;

    public ProviderServiceImpl(ProviderRepo providerRepo, ProviderMapper providerMapper, ProviderListRepo providerListRepo) {
        this.providerRepo = providerRepo;
        this.providerMapper = providerMapper;
        this.providerListRepo = providerListRepo;
    }

    //Random random;

    @Override
    public ProviderDto saveProvider(ProviderDto provider) {
        Provider check = providerRepo.findByPhone(provider.getPhone());
        if(check != null){
            throw new ProviderAPIException(HttpStatus.ALREADY_REPORTED, "Provider already exists");
        }
        else {
            Random random = new Random();
            int rdNumber = random.nextInt(999);
            String codeHeader = String.join("-", "PROV",
                    provider.getFirstName().substring(0,3).toUpperCase(),
                    provider.getLastName().substring(0,2).toUpperCase(),
                    String.valueOf(rdNumber), "00-");
            long nbProv = providerRepo.count();

            Provider savedProv = providerMapper.DtoToModel(provider);
            savedProv.setCreatedAt(LocalDate.now());
            savedProv.setCodeProvider(codeHeader + (nbProv + 1));
            providerRepo.save(savedProv);
            return providerMapper.ModelToDto(savedProv);

        }
    }

    @Override
    public ProviderDto updateProvider(Long providerId, ProviderDto updatedProvider) {
        Provider provider = providerRepo.findById(providerId).get();

        if(provider == null){
            throw new ProviderAPIException(HttpStatus.NOT_FOUND, "Provider not found");
        }
        else {
            provider.setFirstName(updatedProvider.getFirstName());
            provider.setLastName(updatedProvider.getLastName());
            provider.setEmail(updatedProvider.getEmail());
            provider.setPhone(updatedProvider.getPhone());
            provider.setSnAddress(updatedProvider.getSnAddress());
            provider.setUsAddress(updatedProvider.getUsAddress());
            provider.setUpdatedAt(LocalDate.now());
            providerRepo.save(provider);

            return providerMapper.ModelToDto(provider);
        }
    }

    @Override
    public void deleteProvider(Long providerId) {

        Provider provider = providerRepo.findById(providerId).
                orElseThrow(() -> new ProviderAPIException(HttpStatus.NOT_FOUND, "Provider not found"));

        if(provider.getCreatedAt().isEqual(LocalDate.now())){
            providerRepo.delete(provider);
        }
        else {
            provider.setDeleted(true);
            providerRepo.save(provider);
        }

    }

    @Override
    public List<ProviderDto> getProviderList() {
        return providerMapper.ModelsToDto(providerRepo.findActiveProviders());
    }

    @Override
    public ProviderDto getProviderById(Long providerId) {
        Provider provider = providerRepo.findById(providerId).get();
        if(provider == null){
            throw new ProviderAPIException(HttpStatus.NOT_FOUND, "Provider not found");
        }
        else {
            return providerMapper.ModelToDto(provider);
        }
    }

    @Override
    public ProviderDto getProviderByCode(String providerCode){
        Provider provider = providerRepo.findByCodeProvider(providerCode);
        if(provider == null){
            throw new ProviderAPIException(HttpStatus.NOT_FOUND, "Provider not found");
        }
        else {
            return providerMapper.ModelToDto(provider);
        }
    }
}
