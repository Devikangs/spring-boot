package com.devikangscode;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;
    private final AiService aiService;

    public SoftwareEngineerService(
            SoftwareEngineerRepository softwareEngineerRepository,
            AiService aiService
            ) {
        this.softwareEngineerRepository = softwareEngineerRepository;
        this.aiService = aiService;
    }

    public List<SoftwareEngineer> getAllSoftwareEngineers(){
        return softwareEngineerRepository.findAll();
    }

    public void insertSoftwareEngineer(
            SoftwareEngineer softwareEngineer
    ) {
        String prompt = """
                Based on the programming tech stack %s that %s has been given
                provide a full learning path and recommendations for this person.
                """.formatted(
                        softwareEngineer.getTechStack(),
                softwareEngineer.getName()
        );
        String chatRes = aiService.chat(prompt);
        softwareEngineer.setLearningPathRecommendation(chatRes);
        softwareEngineerRepository.save(softwareEngineer);
    }

    public SoftwareEngineer getSoftwareEngineerById(
            Integer id
    ) {
        return softwareEngineerRepository.findById(id)
                .orElseThrow(()-> new IllegalStateException(
                        id+" not found"));
    }

    public void deleteSoftwareEngineer(
            Integer id) {
        softwareEngineerRepository.deleteById(id);
    }

    public void updateSoftwareEngineer(
            Integer id,
            SoftwareEngineer softwareEngineer
    ) {
        var entity = softwareEngineerRepository.findById(id)
                        .orElseThrow(()->new IllegalStateException(id+ " not found"));
        entity.setName(softwareEngineer.getName());
        entity.setTechStack(softwareEngineer.getTechStack());
        softwareEngineerRepository.save(entity);
    }
}
