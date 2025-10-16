package tn.itbs.louayamor.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tn.itbs.louayamor.models.Label;
import tn.itbs.louayamor.repositories.LabelRepository;

import java.util.Optional;

@Service
public class LabelService {

    @Autowired
    private LabelRepository labelRepository;

    public Label createLabel(Label label) {
        return labelRepository.save(label);
    }

    public Optional<Label> getLabelById(Long id) {
        return labelRepository.findById(id);
    }

    public Label updateLabel(Label label) {
        return labelRepository.save(label);
    }

    public void deleteLabel(Long id) {
        labelRepository.deleteById(id);
    }
}
