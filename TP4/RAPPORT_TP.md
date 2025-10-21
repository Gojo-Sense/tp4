# Rapport TP - Application de Gestion avec Hibernate

## Vue d'ensemble du projet

Ce TP présente une application Java complète utilisant Hibernate pour gérer des entités JPA avec une base de données MySQL. Le système gère deux entités principales : **Machine** et **Salle** (Salle).

---

## Architecture du Projet

### Structure des packages

```
src/main/java/
├── DAO/
│   └── IDAO.java                    # Interface générique pour les opérations CRUD
├── entities/
│   ├── Machine.java                 # Entité Machine
│   └── Salle.java                   # Entité Salle
├── services/
│   ├── MachineService.java          # Service pour Machine
│   └── SalleService.java            # Service pour Salle
├── test/
│   └── Test.java                    # Classe de test principale
└── util/
    └── HibernateUtil.java           # Gestion de SessionFactory

src/main/resources/
└── hibernate.cfg.xml                # Configuration Hibernate

src/test/java/services/
├── MachineServiceTest.java          # Tests unitaires pour Machine
└── SalleServiceTest.java            # Tests unitaires pour Salle
```

---

## Technologies Utilisées

| Technologie | Version | Utilisation |
|-------------|---------|-------------|
| **Java** | 17 | Langage de programmation |
| **Maven** | 3.6+ | Gestion des dépendances |
| **Hibernate Core** | 5.6.9.Final | ORM (Object-Relational Mapping) |
| **MySQL Connector** | 8.0.29 | Connecteur base de données |
| **JPA API** | 2.2 | Annotations de persistence |
| **JUnit** | 4.13.2 | Framework de tests unitaires |

---

## Configuration

### 1. Dépendances Maven (pom.xml)

```xml
<dependencies>
    <dependency>
        <groupId>org.hibernate</groupId>
        <artifactId>hibernate-core</artifactId>
        <version>5.6.9.Final</version>
    </dependency>
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <version>8.0.29</version>
    </dependency>
    <dependency>
        <groupId>javax.persistence</groupId>
        <artifactId>javax.persistence-api</artifactId>
        <version>2.2</version>
    </dependency>
    <dependency>
        <groupId>junit</groupId>
        <artifactId>junit</artifactId>
        <version>4.13.2</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

### 2. Configuration Hibernate (hibernate.cfg.xml)

- **Driver**: `com.mysql.cj.jdbc.Driver`
- **Dialect**: `org.hibernate.dialect.MySQL8Dialect`
- **URL**: `jdbc:mysql://localhost:3306/base`
- **Mode**: `update` (création/mise à jour automatique du schéma)
- **Affichage SQL**: Activé pour le débogage

---

## Entités

### Machine

**Attributs:**
- `id` (int) - Clé primaire auto-générée
- `ref` (String) - Référence de la machine
- `dateAchat` (Date) - Date d'achat
- `salle` (Salle) - Relation Many-to-One vers Salle

**Annotations:**
- `@Entity` - Marque la classe comme entité JPA
- `@Id` + `@GeneratedValue` - Clé primaire auto-incrémentée
- `@Temporal(TemporalType.DATE)` - Format de date
- `@ManyToOne` - Relation avec Salle
- `@NamedQuery` - Requête nommée pour recherche par date

### Salle

**Attributs:**
- `id` (int) - Clé primaire auto-générée
- `code` (String) - Code unique de la salle
- `machines` (List<Machine>) - Relation One-to-Many vers Machine

**Annotations:**
- `@Entity` - Marque la classe comme entité JPA
- `@Table(name = "salles")` - Nom de la table
- `@OneToMany(mappedBy = "salle")` - Relation bidirectionnelle
- `fetch = FetchType.EAGER` - Chargement immédiat des machines

---

## Couche DAO

### Interface IDAO<T>

Interface générique définissant les opérations CRUD standard :

```java
public interface IDAO<T> {
    boolean create(T entity);
    boolean delete(T entity);
    boolean update(T entity);
    T findById(int id);
    List<T> findAll();
}
```

---

## Services

### MachineService

**Implémente:** `IDAO<Machine>`

**Méthodes:**
- `create(Machine)` - Persiste une nouvelle machine
- `delete(Machine)` - Supprime une machine
- `update(Machine)` - Met à jour une machine
- `findById(int)` - Recherche par ID
- `findAll()` - Récupère toutes les machines
- `findBetweenDate(Date, Date)` - Recherche par plage de dates

**Gestion des transactions:**
- Ouverture de session Hibernate
- Début de transaction
- Exécution de l'opération
- Commit ou rollback en cas d'erreur
- Fermeture de la session

### SalleService

**Implémente:** `IDAO<Salle>`

**Méthodes:**
- `create(Salle)` - Persiste une nouvelle salle
- `delete(Salle)` - Supprime une salle
- `update(Salle)` - Met à jour une salle
- `findById(int)` - Recherche par ID
- `findAll()` - Récupère toutes les salles

**Même pattern de gestion des transactions que MachineService**

---

## Tests Unitaires

### SalleServiceTest

#### setUp()
Initialise les instances de `SalleService` et crée une salle de test avant chaque test.

```java
@Before
public void setUp() {
    salleService = new SalleService();
    testRoom = new Salle();
    testRoom.setCode("A101");
    salleService.create(testRoom);
}
```

#### tearDown()
Supprime la salle de test après chaque test pour assurer l'isolation.

```java
@After
public void tearDown() {
    Salle foundSalle = salleService.findById(testRoom.getId());
    if (foundSalle != null) {
        salleService.delete(foundSalle);
    }
}
```

#### Tests implémentés:

1. **testCreate()** - Vérifie que la salle est créée avec un ID
2. **testFindById()** - Vérifie la récupération par identifiant
3. **testUpdate()** - Modifie le code et vérifie la mise à jour
4. **testDelete()** - Supprime et vérifie l'absence dans la BD
5. **testFindAll()** - Vérifie la récupération de toutes les salles

### MachineServiceTest

#### setUp()
Initialise `MachineService`, `SalleService`, crée une salle et une machine de test.

```java
@Before
public void setUp() {
    machineService = new MachineService();
    salleService = new SalleService();
    testRoom = new Salle("A101");
    salleService.create(testRoom);
    
    testMachine = new Machine();
    testMachine.setRef("MACH-001");
    testMachine.setDateAchat(new Date());
    testMachine.setSalle(testRoom);
    machineService.create(testMachine);
}
```

#### tearDown()
Supprime la machine puis la salle après chaque test.

```java
@After
public void tearDown() {
    Machine foundMachine = machineService.findById(testMachine.getId());
    if (foundMachine != null) {
        machineService.delete(foundMachine);
    }
    
    Salle foundSalle = salleService.findById(testRoom.getId());
    if (foundSalle != null) {
        salleService.delete(foundSalle);
    }
}
```

#### Tests implémentés:

1. **testCreate()** - Vérifie la création de la machine
2. **testFindById()** - Vérifie la récupération par ID
3. **testUpdate()** - Modifie la référence et vérifie la mise à jour
4. **testDelete()** - Supprime et vérifie l'absence
5. **testFindBetweenDate()** - Vérifie la recherche par plage de dates
   - Utilise une date d'hier à aujourd'hui
   - Vérifie que la machine créée aujourd'hui est trouvée

---

## Utilitaires

### HibernateUtil

Classe utilitaire pour la gestion du `SessionFactory` Hibernate :

```java
public class HibernateUtil {
    private static final SessionFactory sessionFactory;
    
    static {
        try {
            sessionFactory = new Configuration()
                .configure()
                .buildSessionFactory();
        } catch (Throwable exception) {
            System.err.println("SessionFactory creation failed: " + exception);
            throw new ExceptionInInitializerError(exception);
        }
    }
    
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
```

**Caractéristiques:**
- Pattern Singleton pour SessionFactory
- Initialisation au chargement de la classe
- Gestion des erreurs d'initialisation

---

## Exécution

### Prérequis

1. **Base de données MySQL** en cours d'exécution
2. Créer la base de données :
   ```sql
   CREATE DATABASE base;
   ```
3. Configurer les credentials dans `hibernate.cfg.xml`

### Compilation et tests

```bash
# Compilation
mvn clean compile

# Exécution des tests
mvn test

# Exécution de l'application principale
mvn exec:java -Dexec.mainClass="test.Test"
```

---

## Fonctionnalités Principales

### Opérations CRUD complètes
✅ Création d'entités (Machine et Salle)  
✅ Lecture par ID et récupération de toutes les entités  
✅ Mise à jour d'entités existantes  
✅ Suppression d'entités  

### Requêtes personnalisées
✅ Recherche de machines par plage de dates (Named Query)  
✅ Gestion des relations bidirectionnelles (One-to-Many / Many-to-One)  

### Gestion des transactions
✅ Transactions automatiques avec commit/rollback  
✅ Gestion appropriée des sessions Hibernate  
✅ Fermeture des ressources dans finally blocks  

### Tests unitaires
✅ Couverture complète des opérations CRUD  
✅ Tests d'isolation (setUp/tearDown)  
✅ Assertions JUnit pour validation  

---

## Points Clés du TP

### 1. Configuration Maven
- Définition des dépendances Hibernate, MySQL, JPA et JUnit
- Configuration du compilateur Java 17

### 2. Mapping JPA
- Utilisation des annotations JPA (@Entity, @Id, @ManyToOne, etc.)
- Configuration des relations bidirectionnelles
- Named Queries pour requêtes personnalisées

### 3. Pattern DAO
- Interface générique pour réutilisabilité
- Implémentation dans les services
- Séparation des responsabilités

### 4. Gestion Hibernate
- SessionFactory centralisée
- Gestion manuelle des transactions
- Pattern try-catch-finally pour les ressources

### 5. Tests JUnit
- Tests d'isolation avec @Before et @After
- Validation des opérations CRUD
- Tests de requêtes personnalisées

---

## Résultat Final

À la fin de ce TP, une **application Java complète** utilisant **Hibernate** pour gérer des entités JPA avec une base de données **MySQL** a été mise en place avec succès.

Les étapes ont couvert :
- ✅ Configuration des dépendances Maven
- ✅ Création des entités avec annotations JPA
- ✅ Implémentation des services avec pattern DAO
- ✅ Configuration Hibernate et gestion SessionFactory
- ✅ Tests unitaires complets pour valider la persistance

**L'application est fonctionnelle et testée**, prête pour une utilisation en production ou une extension future.

---

## Améliorations Possibles

1. **Gestion des exceptions personnalisées**
2. **Logging avec SLF4J/Log4j**
3. **Connection pooling (C3P0 ou HikariCP)**
4. **Utilisation de Spring Data JPA**
5. **Tests d'intégration avec base H2 en mémoire**
6. **API REST avec Spring Boot**
7. **Validation des données avec Bean Validation**

---

**Auteur:** Mohamed Fatih  
**Date:** Octobre 2025  
**Technologie:** Java 17, Hibernate 5.6.9, MySQL 8.0, JUnit 4.13.2
