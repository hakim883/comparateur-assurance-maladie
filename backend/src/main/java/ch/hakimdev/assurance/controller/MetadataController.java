package ch.hakimdev.assurance.controller;

import ch.hakimdev.assurance.model.Canton;
import ch.hakimdev.assurance.model.PlanType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Small convenience endpoint so the frontend filter form can populate its
 * canton/type dropdowns without hard-coding the enum values twice.
 */
@RestController
@RequestMapping("/api/metadata")
public class MetadataController {

    @GetMapping("/cantons")
    public Canton[] cantons() {
        return Canton.values();
    }

    @GetMapping("/plan-types")
    public PlanType[] planTypes() {
        return PlanType.values();
    }
}
