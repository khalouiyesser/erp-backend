package tn.khalouisoft.erp_backend.config

import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.crypto.password.PasswordEncoder
import tn.khalouisoft.erp_backend.entities.ennums.FrequenceCharge
import tn.khalouisoft.erp_backend.entities.ennums.StatutCharge
import tn.khalouisoft.erp_backend.entities.ennums.StatutClient
import tn.khalouisoft.erp_backend.entities.ennums.StatutEmploye
import tn.khalouisoft.erp_backend.entities.ennums.UserRole
import tn.khalouisoft.erp_backend.entities.models.Categorie
import tn.khalouisoft.erp_backend.entities.models.Charge
import tn.khalouisoft.erp_backend.entities.models.Client
import tn.khalouisoft.erp_backend.entities.models.Employe
import tn.khalouisoft.erp_backend.entities.models.Fournisseur
import tn.khalouisoft.erp_backend.entities.models.Produit
import tn.khalouisoft.erp_backend.entities.models.User
import tn.khalouisoft.erp_backend.repository.CategorieRepository
import tn.khalouisoft.erp_backend.repository.ChargeRepository
import tn.khalouisoft.erp_backend.repository.ClientRepository
import tn.khalouisoft.erp_backend.repository.EmployeRepository
import tn.khalouisoft.erp_backend.repository.FournisseurRepository
import tn.khalouisoft.erp_backend.repository.ProduitRepository
import tn.khalouisoft.erp_backend.repository.UserRepository
import java.math.BigDecimal
import java.time.LocalDate

@Configuration
class DataInitializer {

    @Bean
    fun initData(
        userRepository: UserRepository,
        clientRepository: ClientRepository,
        categorieRepository: CategorieRepository,
        produitRepository: ProduitRepository,
        fournisseurRepository: FournisseurRepository,
        employeRepository: EmployeRepository,
        chargeRepository: ChargeRepository,
        passwordEncoder: PasswordEncoder
    ): CommandLineRunner = CommandLineRunner {

        // ===== USER ADMIN =====
        if (!userRepository.existsByEmail("admin@erp.tn")) {
            userRepository.save(
                User(
                    nom = "Khaloui Admin",
                    email = "admin@erp.tn",
                    password = passwordEncoder.encode("admin123"),
                    role = UserRole.ADMIN
                )
            )
            println("✅ Utilisateur admin créé: admin@erp.tn / admin123")
        }

        // ===== CATEGORIES =====
        val cats = listOf("Électronique", "Informatique", "Mobilier", "Fournitures", "Alimentaire")
        cats.forEach { nom ->
            if (!categorieRepository.existsByNom(nom)) {
                categorieRepository.save(Categorie(nom = nom))
            }
        }
        println("✅ Catégories initialisées")

        // ===== CLIENTS =====
        if (clientRepository.count() == 0L) {
            listOf(
                Client(
                    nom = "Société Alpha",
                    email = "alpha@gmail.com",
                    telephone = "+216 71 234 567",
                    ville = "Tunis",
                    statut = StatutClient.ACTIF,
                    totalAchats = BigDecimal("12500.000"),
                    dateCreation = LocalDate.of(2024, 1, 15)
                ),
                Client(nom="Beta Corp", email="beta@corp.tn", telephone="+216 73 456 789", ville="Sfax", statut=StatutClient.ACTIF, totalAchats=BigDecimal("8300.000"), dateCreation=LocalDate.of(2024,2,20)),
                Client(nom="Gamma SARL", email="gamma@sarl.com", telephone="+216 72 567 890", ville="Sousse", statut=StatutClient.INACTIF, totalAchats=BigDecimal("3200.000"), dateCreation=LocalDate.of(2024,3,10)),
                Client(nom="Delta Trading", email="delta@trading.tn", telephone="+216 74 678 901", ville="Monastir", statut=StatutClient.ACTIF, totalAchats=BigDecimal("21000.000"), dateCreation=LocalDate.of(2024,1,5)),
                Client(nom="Epsilon Market", email="epsilon@market.com", telephone="+216 75 789 012", ville="Nabeul", statut=StatutClient.ACTIF, totalAchats=BigDecimal("6700.000"), dateCreation=LocalDate.of(2024,4,12)),
                Client(nom="Zeta Industries", email="zeta@ind.tn", telephone="+216 76 890 123", ville="Bizerte", statut=StatutClient.INACTIF, totalAchats=BigDecimal("900.000"), dateCreation=LocalDate.of(2024,5,1)),
            ).forEach { clientRepository.save(it) }
            println("✅ Clients initialisés")
        }

        // ===== PRODUITS =====
        if (produitRepository.count() == 0L) {
            val infoCat = categorieRepository.findByNom("Informatique").orElse(null)
            val elecCat = categorieRepository.findByNom("Électronique").orElse(null)
            val mobCat = categorieRepository.findByNom("Mobilier").orElse(null)
            val fourCat = categorieRepository.findByNom("Fournitures").orElse(null)

            listOf(
                Produit(
                    reference = "PRD-001",
                    nom = "Laptop Dell XPS 15",
                    categorie = infoCat,
                    prixAchat = BigDecimal("1200.000"),
                    prixVente = BigDecimal("1800.000"),
                    stock = 15,
                    stockMin = 5
                ),
                Produit(reference="PRD-002", nom="Écran Samsung 27\"", categorie=elecCat, prixAchat=BigDecimal("280.000"), prixVente=BigDecimal("450.000"), stock=8, stockMin=3),
                Produit(reference="PRD-003", nom="Chaise ergonomique", categorie=mobCat, prixAchat=BigDecimal("150.000"), prixVente=BigDecimal("280.000"), stock=3, stockMin=5),
                Produit(reference="PRD-004", nom="Ramette papier A4", categorie=fourCat, prixAchat=BigDecimal("4.000"), prixVente=BigDecimal("8.000"), stock=200, stockMin=50, unite="ramette"),
                Produit(reference="PRD-005", nom="Clavier mécanique", categorie=infoCat, prixAchat=BigDecimal("80.000"), prixVente=BigDecimal("150.000"), stock=22, stockMin=8),
                Produit(reference="PRD-006", nom="Souris sans fil", categorie=infoCat, prixAchat=BigDecimal("25.000"), prixVente=BigDecimal("55.000"), stock=30, stockMin=10),
                Produit(reference="PRD-007", nom="Webcam HD", categorie=elecCat, prixAchat=BigDecimal("60.000"), prixVente=BigDecimal("120.000"), stock=2, stockMin=5),
            ).forEach { produitRepository.save(it) }
            println("✅ Produits initialisés")
        }

        // ===== FOURNISSEURS =====
        if (fournisseurRepository.count() == 0L) {
            listOf(
                Fournisseur(
                    nom = "TechSupply SA",
                    email = "tech@supply.tn",
                    telephone = "+216 71 111 222",
                    ville = "Tunis"
                ),
                Fournisseur(nom="Global Import", email="global@import.com", telephone="+216 73 333 444", ville="Sfax"),
                Fournisseur(nom="Bureau Plus", email="bureau@plus.tn", telephone="+216 72 555 666", ville="Sousse"),
            ).forEach { fournisseurRepository.save(it) }
            println("✅ Fournisseurs initialisés")
        }

        // ===== EMPLOYES =====
        if (employeRepository.count() == 0L) {
            listOf(
                Employe(
                    matricule = "EMP-001",
                    nom = "Ben Ali Mohamed",
                    poste = "Directeur",
                    departement = "Direction",
                    salaire = BigDecimal("4500.000"),
                    dateEmbauche = LocalDate.of(2022, 1, 1),
                    email = "benali@erp.tn",
                    telephone = "+216 71 100 200"
                ),
                Employe(matricule="EMP-002", nom="Trabelsi Sana", poste="Comptable", departement="Finance", salaire=BigDecimal("2800.000"), dateEmbauche=LocalDate.of(2022,3,15), email="trabelsi@erp.tn", telephone="+216 71 200 300"),
                Employe(matricule="EMP-003", nom="Gharbi Youssef", poste="Commercial", departement="Ventes", salaire=BigDecimal("2200.000"), dateEmbauche=LocalDate.of(2023,1,10), email="gharbi@erp.tn", telephone="+216 71 300 400"),
                Employe(matricule="EMP-004", nom="Mansouri Leila", poste="RH Manager", departement="RH", salaire=BigDecimal("3200.000"), dateEmbauche=LocalDate.of(2022,6,1), email="mansouri@erp.tn", telephone="+216 71 400 500"),
                Employe(matricule="EMP-005", nom="Hamdi Karim", poste="Développeur", departement="IT", salaire=BigDecimal("3500.000"), dateEmbauche=LocalDate.of(2023,5,20), email="hamdi@erp.tn", telephone="+216 71 500 600", statut= StatutEmploye.CONGE),
            ).forEach { employeRepository.save(it) }
            println("✅ Employés initialisés")
        }

        // ===== CHARGES =====
        if (chargeRepository.count() == 0L) {
            listOf(
                Charge(
                    libelle = "Loyer bureau",
                    categorie = "Immobilier",
                    montant = BigDecimal("1200.000"),
                    frequence = FrequenceCharge.MENSUELLE,
                    dateProchaine = LocalDate.now().plusDays(10),
                    statut = StatutCharge.EN_ATTENTE
                ),
                Charge(libelle="Électricité & eau", categorie="Utilities", montant=BigDecimal("350.000"), frequence=FrequenceCharge.MENSUELLE, dateProchaine=LocalDate.now().plusDays(14), statut=StatutCharge.EN_ATTENTE),
                Charge(libelle="Assurance", categorie="Assurance", montant=BigDecimal("800.000"), frequence=FrequenceCharge.ANNUELLE, dateProchaine=LocalDate.of(2025,6,1), statut=StatutCharge.PAYEE),
                Charge(libelle="Internet & Téléphone", categorie="Telecom", montant=BigDecimal("120.000"), frequence=FrequenceCharge.MENSUELLE, dateProchaine=LocalDate.now().plusDays(5), statut=StatutCharge.PAYEE),
                Charge(libelle="Maintenance matériel", categorie="IT", montant=BigDecimal("200.000"), frequence=FrequenceCharge.TRIMESTRIELLE, dateProchaine=LocalDate.of(2025,4,1), statut=StatutCharge.EN_ATTENTE),
            ).forEach { chargeRepository.save(it) }
            println("✅ Charges initialisées")
        }

        println("\n🚀 ERP Backend démarré avec succès!")
        println("📍 URL: http://localhost:8080")
        println("🔑 Login: POST /api/auth/login")
        println("   { \"email\": \"admin@erp.tn\", \"password\": \"admin123\" }")
    }
}
