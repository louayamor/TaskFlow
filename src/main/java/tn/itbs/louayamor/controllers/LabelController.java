package tn.itbs.louayamor.controllers;

import tn.itbs.louayamor.models.Label;
import tn.itbs.louayamor.services.LabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/labels")
public class LabelController {

    @Autowired
    private LabelService labelService;

    @PostMapping
    public Label createLabel(@RequestBody Label label) {
        return labelService.createLabel(label);
    }

    @GetMapping("/{id}")
    public Optional<Label> getLabelById(@PathVariable Long id) {
        return labelService.getLabelById(id);
    }

    @PutMapping
    public Label updateLabel(@RequestBody Label label) {
        return labelService.updateLabel(label);
    }

    @DeleteMapping("/{id}")
    public void deleteLabel(@PathVariable Long id) {
        labelService.deleteLabel(id);
    }
}
