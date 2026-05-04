# SDIA Enset Spring MVC

Application Spring Boot MVC avec Spring Security et Thymeleaf pour la gestion de produits.

## 📁 Structure du Projet

```
net.kaoutar.sdiaensetspringmvc/
├── SdiaEnsetSpringMvcApplication.java
├── entities/
│   └── Product.java
├── repsoitory/
│   └── ProductRepository.java
├── web/
│   └── ProductController.java
└── sec/
    └── SecurityConfig.java
```

## 🔧 Dépendances Principales

- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Security
- Spring Boot Starter Thymeleaf
- Lombok
- H2 Database (ou autre)
- Jakarta Validation

## 👥 Utilisateurs Par Défaut

| Username | Password | Rôles |
|----------|----------|-------|
| user1 | 1234 | USER |
| user2 | 1234 | USER |
| admin | 1234 | USER, ADMIN |

## 🛣️ Endpoints

| Méthode | URL | Rôle | Description |
|---------|-----|------|-------------|
| GET | `/` | - | Redirection vers /user/index |
| GET | `/user/index` | USER | Liste des produits |
| GET | `/admin/newProduct` | ADMIN | Formulaire création produit |
| POST | `/admin/saveProduct` | ADMIN | Enregistrer produit |
| POST | `/admin/delete` | ADMIN | Supprimer produit |
| GET | `/login` | - | Page connexion |
| GET | `/logout` | - | Déconnexion |
| GET | `/notAuthorized` | - | Erreur accès refusé |

## 📊 Modèle de Données

### Product

```java
@Entity
public class Product {
    @Id @GeneratedValue
    private Long id;
    
    @NotEmpty
    @Size(min = 3, max = 50)
    private String name;
    
    @Min(0)
    private double price;
    
    @Min(1)
    private double quantity;
}
```

## 🔐 Configuration Sécurité

- **PasswordEncoder**: BCryptPasswordEncoder
- **UserDetails**: InMemoryUserDetailsManager
- **Authentification**: Form-based login
- **CSRF**: Activé
- **Autorisation**: Basée sur les rôles (@PreAuthorize)

## ⚙️ Configuration application.properties

```properties
spring.jpa.hibernate.ddl-auto=update
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.h2.console.enabled=true
spring.application.name=sdia-enset-spring-mvc
server.port=8080
```

## 📄 Templates Requis

Créer les fichiers Thymeleaf dans `src/main/resources/templates/`:

- `products.html` - Liste des produits
- `new-product.html` - Formulaire création produit
- `login.html` - Page d'authentification
- `notAuthorized.html` - Page erreur accès refusé

## Démarrage

```bash
# Compiler et lancer
mvn spring-boot:run

# L'application démarre avec 3 produits d'exemple
```

## 📝 Notes Importantes

- Les utilisateurs et mots de passe sont stockés en mémoire
- La base de données H2 se réinitialise à chaque redémarrage
- Les validations sont appliquées au niveau entité
- La sécurité est gérée au niveau contrôleur (@PreAuthorize)
