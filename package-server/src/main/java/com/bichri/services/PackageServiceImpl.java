package com.bichri.services;

import com.bichri.dtos.*;
import com.bichri.entities.EmailRequest;
import com.bichri.entities.Package;
import com.bichri.entities.SmsRequest;
import com.bichri.enums.PackageStatus;
import com.bichri.exceptions.PackageAPIException;
import com.bichri.mappers.PackageMapper;
import com.bichri.repos.PackageRepo;
import com.bichri.sms.TwilioConfiguration;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.rest.api.v2010.account.MessageCreator;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
@Transactional
public class PackageServiceImpl implements PackageService {

    private final PackageRepo packageRepo;
    private final PackageMapper packageMapper;
    private final ClientFeignClient clientFeignClient;
    private final TravelFeignClient travelFeignClient;
    private final TwilioConfiguration twilioConfiguration;
    private final JavaMailSender mailSender;

    public PackageServiceImpl(PackageRepo packageRepo, PackageMapper packageMapper,
                              ClientFeignClient clientFeignClient, TravelFeignClient travelFeignClient,
                              TwilioConfiguration twilioConfiguration, JavaMailSender mailSender) {
        this.packageRepo = packageRepo;
        this.packageMapper = packageMapper;
        this.clientFeignClient = clientFeignClient;
        this.travelFeignClient = travelFeignClient;
        this.twilioConfiguration = twilioConfiguration;
        this.mailSender = mailSender;
    }

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    public PackageDto savePackage(PackageDto packageDto) {

        Package checkPack = packageRepo.findByWeightAndCodeClientAndTravelCode(packageDto.getWeight(),
                packageDto.getCodeClient(), packageDto.getTravelCode());
        if (checkPack != null) {
            throw new PackageAPIException(HttpStatus.ALREADY_REPORTED, "A package with same weight in the same travel is already saved for this client !");
        }

        else {
            Random random = new Random();
            int rdNumber = random.nextInt(999);
            String headerCode = String.join("-", "PCK", String.valueOf(rdNumber), "00-");
            long nbPack = packageRepo.count();

            TravelAPIResponseDto travel = travelFeignClient.getTravelByCode(packageDto.getTravelCode());
            ClientDto client = clientFeignClient.getClientByCode(packageDto.getCodeClient());
            Package savedPackage = packageMapper.DtoToModel(packageDto);

            savedPackage.setCodeClient(client.getCodeClient());
            savedPackage.setTravelCode(travel.getTravelDto().getTravelCode());
            savedPackage.setPackageStatus(PackageStatus.PENDING);
            savedPackage.setPackageCode(headerCode + (nbPack + 1));

            packageRepo.save(savedPackage);

            /* Send message to costumer to inform the package is pickup
             * Twilio used as provider for message */
            // *****************************************************************************************************
//            PhoneNumber To = new PhoneNumber(client.getPhone());
//            PhoneNumber From = new PhoneNumber(twilioConfiguration.getPhoneNumber());
            String message = "Dear " + client.getFirstName() +
                    " your package from " + travel.getTravelDto().getOrigin() + " has been pickup, the weight is: "
                    + savedPackage.getWeight() + " pounds and service amount is $ " + savedPackage.getPrice() + "\n"
                    + " Thank you and see you later";

//            MessageCreator creator = Message.creator(To, From, message);
//            creator.create();

            // *****************************************************************************************************

            /* Send email to costumer to inform the package is pickup
             * Java Mail Sender used as provider for email */
            if (isEmailAddressValid(client.getEmail())){
                SimpleMailMessage mailMessage = new SimpleMailMessage();
                mailMessage.setFrom(fromEmail);
                mailMessage.setTo(client.getEmail());
                mailMessage.setSubject("Package from " + travel.getTravelDto().getOrigin() + " pickup");
                mailMessage.setText(message);
                mailSender.send(mailMessage);
            }

            return packageMapper.ModelToDto(savedPackage);

        }

    }

    @Override
    public void sendSms(SmsRequest smsRequest) {

        if(isPhoneNumberValid(smsRequest.getPhoneNumber())){

            PhoneNumber To = new PhoneNumber(smsRequest.getPhoneNumber());
            PhoneNumber From = new PhoneNumber(twilioConfiguration.getPhoneNumber());
            String message = smsRequest.getMessage();

            MessageCreator creator = Message.creator(To,From,message);
            creator.create();
            // log.info("Send sms {}" + smsRequest);
        }
        else
            throw new IllegalArgumentException("The phone number {" + smsRequest.getPhoneNumber() + "} is not valid");

    }

    private boolean isEmailAddressValid(String toEmail) {
        return true;
    }

    private boolean isPhoneNumberValid(String phoneNumber) {
        return true;
    }

    @Override
    public void sendEmail(EmailRequest emailRequest) {
        if(isEmailAddressValid(emailRequest.getToEmail())){
            SimpleMailMessage message = new SimpleMailMessage();

            message.setFrom(fromEmail);
            message.setTo(emailRequest.getToEmail());
            message.setSubject(emailRequest.getSubject());
            message.setText(emailRequest.getMessage());

            mailSender.send(message);
        }
        else
            throw new IllegalArgumentException("The email address {" + emailRequest.getToEmail() + "} is not valid");
    }

    @Override
    public String uploadPackageImage(MultipartFile file) throws IOException {
        String fileName = UUID.randomUUID().toString();

        Path filePath = Paths.get(System.getProperty("user.home"), "Documents",
                "Developpement", "Front-End-Project", "bichri-cargo-mgr-fe", "src", "assets",
                "packages-images", fileName + ".png");
        Files.copy(file.getInputStream(), filePath);

        return filePath.toUri().toString();
    }

    @Override
    public byte[] getPackageImage(String packageId) throws IOException {
       Package pack = packageRepo.findById(packageId).get();
       return Files.readAllBytes(Path.of(URI.create(pack.getPackageImage())));

    }

    @Override
    public PackageDto updatePackage(String packageID, PackageDto updatedPackage) {

        Package pack = packageRepo.findById(packageID).orElseThrow(
                ()-> new PackageAPIException(HttpStatus.NOT_FOUND, "Package not found")
        );

        TravelAPIResponseDto travel = travelFeignClient.getTravelByCode(updatedPackage.getTravelCode());
        ClientDto client = clientFeignClient.getClientByCode(updatedPackage.getCodeClient());

        pack.setTravelCode(travel.getTravelDto().getTravelCode());
        pack.setCodeClient(client.getCodeClient());
        pack.setDetails(updatedPackage.getDetails());
        pack.setWeight(updatedPackage.getWeight());
        pack.setPrice(updatedPackage.getPrice());
        pack.setReceiveDate(updatedPackage.getReceiveDate());
        pack.setNbPackage(updatedPackage.getNbPackage());
        packageRepo.save(pack);


        return packageMapper.ModelToDto(pack);
    }

    @Override
    public List<PackageDto> getAllCurrentsPackages() {
        return packageMapper.ModelsToDtoList(packageRepo.getAllCurrentPackages());
    }

    @Override
    public void cancelPackage(String packageCode) {

    }

    @Override
    public void setPackageReadyForPickUp(String packageCode) {

    }

    @Override
    public PackAPIResponseDto getPackageById(Long packageId) {
        return null;
    }

    @Override
    public PackageDto getPackageByCode(String codePackage) {
        return packageMapper.ModelToDto(packageRepo.findByPackageCode(codePackage));
    }

    @Override
    public void markPackagePayed(String packageCode) {

        Package pack = packageRepo.findByPackageCode(packageCode);
        if (pack == null) {
            throw new PackageAPIException(HttpStatus.NOT_FOUND, "Package not found");
        }

        pack.setPackageStatus(PackageStatus.PAID);
        packageRepo.save(pack);
    }

    @Override
    public void markPendingPackage(String packageCode) {

        Package pack = packageRepo.findByPackageCode(packageCode);
        if (pack == null) {
            throw new PackageAPIException(HttpStatus.NOT_FOUND, "Package not found");
        }

        pack.setPackageStatus(PackageStatus.PENDING);
        packageRepo.save(pack);

    }
}
