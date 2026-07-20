package ch.hakimdev.assurance.config;

import ch.hakimdev.assurance.model.Canton;
import ch.hakimdev.assurance.model.InsurancePlan;
import ch.hakimdev.assurance.model.Insurer;
import ch.hakimdev.assurance.model.PlanType;
import ch.hakimdev.assurance.repository.InsurancePlanRepository;
import ch.hakimdev.assurance.repository.InsurerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Seeds the in-memory H2 database with fictional sample data on every
 * startup. All insurer names below are invented for demo purposes and do
 * not refer to any real Swiss insurance company. Premiums and coverage
 * descriptions are illustrative only.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final InsurerRepository insurerRepository;
    private final InsurancePlanRepository planRepository;

    public DataSeeder(InsurerRepository insurerRepository, InsurancePlanRepository planRepository) {
        this.insurerRepository = insurerRepository;
        this.planRepository = planRepository;
    }

    @Override
    public void run(String... args) {
        if (planRepository.count() > 0) {
            return; // already seeded
        }

        Insurer alpina = insurerRepository.save(new Insurer("Alpina Santé"));
        Insurer helveticare = insurerRepository.save(new Insurer("HelvetiCare"));
        Insurer lemanSante = insurerRepository.save(new Insurer("Léman Assurances"));
        Insurer cristal = insurerRepository.save(new Insurer("Cristal Mutuelle"));
        Insurer nordis = insurerRepository.save(new Insurer("Nordis Assurance"));

        // --- BASIC (LAMal/KVG) plans -------------------------------------------------
        save(alpina, PlanType.BASIC, "Alpina Basic Standard", Canton.GE,
                money(410), money(300), "Assurance de base LAMal avec libre choix du médecin.");
        save(alpina, PlanType.BASIC, "Alpina Basic Telmed", Canton.GE,
                money(365), money(1500), "Modèle télémédecine : premier contact par téléphone avant consultation.");
        save(helveticare, PlanType.BASIC, "HelvetiCare Médecin de famille", Canton.VD,
                money(375), money(500), "Modèle médecin de famille, réduction de prime en échange d'un réseau restreint.");
        save(helveticare, PlanType.BASIC, "HelvetiCare Basic", Canton.VD,
                money(420), money(300), "Assurance de base LAMal classique, libre choix du prestataire.");
        save(lemanSante, PlanType.BASIC, "Léman Basic HMO", Canton.GE,
                money(340), money(2500), "Modèle HMO : suivi par un centre de santé partenaire, franchise élevée.");
        save(lemanSante, PlanType.BASIC, "Léman Basic Standard", Canton.VD,
                money(400), money(1000), "Assurance de base LAMal, franchise intermédiaire.");
        save(cristal, PlanType.BASIC, "Cristal Basic Zurich", Canton.ZH,
                money(355), money(300), "Assurance de base LAMal, tarifs adaptés au canton de Zurich.");
        save(cristal, PlanType.BASIC, "Cristal Basic Telmed ZH", Canton.ZH,
                money(310), money(2500), "Modèle télémédecine avec franchise maximale, primes réduites.");
        save(nordis, PlanType.BASIC, "Nordis Basic Berne", Canton.BE,
                money(330), money(500), "Assurance de base LAMal, modèle médecin de famille en option.");
        save(nordis, PlanType.BASIC, "Nordis Basic Confort", Canton.BE,
                money(385), money(300), "Assurance de base LAMal avec franchise minimale.");
        save(alpina, PlanType.BASIC, "Alpina Basic Jeunes", Canton.VD,
                money(295), money(1500), "Tarif préférentiel jeunes adultes (18-25 ans), franchise élevée recommandée.");
        save(helveticare, PlanType.BASIC, "HelvetiCare Basic HMO ZH", Canton.ZH,
                money(345), money(2000), "Modèle HMO à Zurich, réseau de cabinets partenaires.");

        // --- SUPPLEMENTARY (LCA/VVG) plans ------------------------------------------
        save(alpina, PlanType.SUPPLEMENTARY, "Alpina Confort Hospitalisation", Canton.GE,
                money(85), money(0), "Chambre semi-privée en cas d'hospitalisation, libre choix de l'hôpital en Suisse.");
        save(helveticare, PlanType.SUPPLEMENTARY, "HelvetiCare Dentaire Plus", Canton.VD,
                money(45), money(0), "Couverture des soins dentaires courants et orthodontie partielle.");
        save(lemanSante, PlanType.SUPPLEMENTARY, "Léman Médecines Alternatives", Canton.GE,
                money(28), money(0), "Prise en charge partielle d'ostéopathie, acupuncture et homéopathie.");
        save(cristal, PlanType.SUPPLEMENTARY, "Cristal Hospitalisation Privée", Canton.ZH,
                money(130), money(0), "Chambre privée, libre choix du médecin, couverture Suisse et étranger limitrophe.");
        save(nordis, PlanType.SUPPLEMENTARY, "Nordis Lunettes & Optique", Canton.BE,
                money(15), money(0), "Contribution annuelle aux frais de lunettes et lentilles de contact.");
        save(lemanSante, PlanType.SUPPLEMENTARY, "Léman Confort Ambulatoire", Canton.VD,
                money(38), money(0), "Participation aux frais ambulatoires non couverts par l'assurance de base.");
        save(nordis, PlanType.SUPPLEMENTARY, "Nordis Voyage & Urgences", Canton.BE,
                money(22), money(0), "Couverture des urgences et rapatriement lors de voyages à l'étranger.");
        save(cristal, PlanType.SUPPLEMENTARY, "Cristal Maternité Plus", Canton.ZH,
                money(32), money(0), "Prestations complémentaires liées à la grossesse et à l'accouchement.");

        System.out.println("[DataSeeder] Seeded " + planRepository.count() + " fictional insurance plans (demo data only).");
    }

    private void save(Insurer insurer, PlanType type, String name, Canton canton,
                       BigDecimal premium, BigDecimal deductible, String description) {
        planRepository.save(new InsurancePlan(insurer, type, name, canton, premium, deductible, description));
    }

    private static BigDecimal money(int value) {
        return BigDecimal.valueOf(value);
    }
}
