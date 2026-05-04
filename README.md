═══════════════════════════════════════════════════════════════
    STRUCTURE DU PROJET - SDIA ENSET SPRING MVC
═══════════════════════════════════════════════════════════════

📁 Structure des packages:
─────────────────────────

net.kaoutar.sdiaensetspringmvc/
├── SdiaEnsetSpringMvcApplication.java (classe principale)
│
├── entities/
│   └── Product.java
│
├── repsoitory/
│   └── ProductRepository.java
│
├── web/
│   └── ProductController.java
│
└── sec/
    └── SecurityConfig.java


📋 Description des classes:
──────────────────────────

1. SdiaEnsetSpringMvcApplication.java
   - Classe principale Spring Boot
   - Initialise les données de test avec CommandLineRunner
   - Crée 3 produits d'exemple au démarrage

2. Product.java (dans entities/)
   - Entité JPA
   - Attributs: id, name, price, quantity
   - Validations: NotEmpty, Size, Min
   - Utilise Lombok pour les getters/setters/constructeurs

3. ProductRepository.java (dans repsoitory/)
   - Interface Repository JPA
   - Hérite de JpaRepository<Product, Long>
   - Fournit les opérations CRUD de base

4. ProductController.java (dans web/)
   - Contrôleur MVC Spring
   - Endpoints:
     • GET  /user/index         - Liste les produits (ROLE_USER)
     • GET  /                   - Redirection vers /user/index
     • GET  /admin/newProduct   - Formulaire création (ROLE_ADMIN)
     • POST /admin/saveProduct  - Sauvegarde produit (ROLE_ADMIN)
     • POST /admin/delete       - Supprime produit (ROLE_ADMIN)
     • GET  /login              - Page de connexion
     • GET  /logout             - Déconnexion
     • GET  /notAuthorized      - Page erreur accès refusé

5. SecurityConfig.java (dans sec/)
   - Configuration Spring Security
   - Utilisateurs en mémoire:
     • user1 / 1234 (ROLE_USER)
     • user2 / 1234 (ROLE_USER)
     • admin / 1234 (ROLE_USER, ROLE_ADMIN)
   - Authentification par formulaire
   - Protection CSRF activée
   - Annotation @PreAuthorize pour sécurité au niveau méthode


🔐 Configuration de sécurité:
────────────────────────────

- PasswordEncoder: BCryptPasswordEncoder
- UserDetailsManager: InMemoryUserDetailsManager
- AuthorizeHttpRequests: 
  • /public/** - Accès public
  • /webjars/** - Accès public
  • Autres - Authentification requise
- AccessDenied: Redirection vers /notAuthorized


📝 Dépendances requises (dans pom.xml):
──────────────────────────────────────

- spring-boot-starter-web
- spring-boot-starter-data-jpa
- spring-boot-starter-security
- spring-boot-starter-thymeleaf
- thymeleaf-extras-spring-security6
- lombok
- jakarta.persistence-api
- jakarta.validation-api
- spring-security-config
- h2database (ou autre BD)


Utilisation:
──────────────

1. Placer les fichiers dans leur package respectif
2. Créer les dossiers templates/ avec:
   - products.html (liste des produits)
   - new-product.html (formulaire création)
   - login.html (page connexion)
   - notAuthorized.html (erreur accès)
3. Configurer application.properties:
   spring.jpa.hibernate.ddl-auto=update
   spring.datasource.url=jdbc:h2:mem:testdb
   spring.datasource.driverClassName=org.h2.Driver
   spring.h2.console.enabled=true

4. Lancer l'application


═══════════════════════════════════════════════════════════════
