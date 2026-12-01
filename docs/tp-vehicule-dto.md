# TP Vehicule — DTO, MapStruct, Keywords, jointures et validation

## 1. Fichiers ajoutés / modifiés

| Fichier | Rôle |
|---|---|
| `pom.xml` | Propriété `mapstruct.version` = 1.6.3 (dépendance + `mapstruct-processor`), `spring-boot-starter-validation` |
| `application.properties` | `spring.jpa.properties.hibernate.format_sql=true` (`show-sql` était déjà actif) |
| `domaine/vehicule.java` | Côté inverse `reservations` (`mappedBy = "vehicule"`, aucune colonne ajoutée) pour J4 et J5 |
| `domaine/Agence.java` | Méthode de synchronisation `addVehicule(vehicule)` |
| `WebController/dto/VehiculeResponseDTO` | DTO détaillé : attributs + `nomAgence` + `libellesEquipements` |
| `WebController/dto/VehiculeRequestDTO` | DTO de création + contraintes Bean Validation |
| `WebController/dto/VehiculeResumeDTO` | DTO résumé pour les listes |
| `WebController/dto/NbVehiculesAgenceDTO` | DTO de la requête J8 |
| `WebController/dto/VehiculeMapper` | `toDto`, `toResumeDto`, `toResumeDtoList`, `toEntity`, `toLibelle` |
| `WebController/exception/*` | `ResourceNotFoundException` (404), `BusinessException` (409), `GlobalExceptionHandler` |
| `Repository/IVehiculeRepository` | K1 à K10 (Keywords) et J1 à J8 (JPQL) |
| `Service/IVehiculeServices` + `VehiculeServiceImpl` | `findById`, `findAll`, `create` en DTO, K et J exposés, conversions dans `@Transactional` |
| `WebController/VehiculeRestController` | `add` / `all` / `get/{id}` en DTO, `@Valid`, 201, endpoints K et J en `@PathVariable` |

Remarque : la classe `vehicule` est en minuscule. MapStruct nomme sa variable locale `vehicule` et l'appel
`vehicule.builder()` ne compile plus. Le builder Lombok est donc désactivé pour `toEntity`
(`@BeanMapping(builder = @Builder(disableBuilder = true))`) : MapStruct utilise `new vehicule()` + setters.

## 2. Endpoints (base `/vehicule`)

| Méthode | URL | Résultat |
|---|---|---|
| POST | `/vehicule/add` | 201 + `VehiculeResponseDTO` (statut `DISPONIBLE`), 400 si invalide, 404 si agence inexistante, 409 si immatriculation déjà utilisée |
| GET | `/vehicule/all` | Liste en `VehiculeResumeDTO` |
| GET | `/vehicule/get/{id}` | `VehiculeResponseDTO` (J7 : une seule requête SQL), 404 si absent |
| GET | `/vehicule/recherche/marque/{marque}` | K1 |
| GET | `/vehicule/recherche/categorie/{categorie}/statut/{statut}` | K2 |
| GET | `/vehicule/recherche/tarif/{min}/{max}` | K3 |
| GET | `/vehicule/recherche/modele/{motCle}` | K4 |
| GET | `/vehicule/recherche/categories/{categories}` (ex. `SUV,BERLINE`) | K5 |
| GET | `/vehicule/recherche/immatriculation/{immatriculation}/existe` | K6 |
| GET | `/vehicule/recherche/nombre/statut/{statut}` | K7 |
| GET | `/vehicule/recherche/top3-moins-chers` | K8 |
| GET | `/vehicule/recherche/agence/{agenceId}` | K9 |
| GET | `/vehicule/recherche/sans-agence` | K10 |
| GET | `/vehicule/ville/{ville}` | J1 |
| GET | `/vehicule/equipement/{libelle}` | J2 |
| GET | `/vehicule/equipements/min/{n}` | J3 |
| GET | `/vehicule/client/{clientId}` | J4 |
| GET | `/vehicule/jamais-reserves` | J5 |
| GET | `/vehicule/maintenance/{date}` (format `yyyy-MM-dd`) | J6 |
| GET | `/vehicule/get/{id}` | J7 |
| GET | `/vehicule/nombre-par-agence` | J8 |

Exemple de corps valide pour `POST /vehicule/add` :

```json
{
  "immatriculation": "170TU6006",
  "marque": "Dacia",
  "modele": "Logan",
  "categorie": "BERLINE",
  "tarifJournalier": 70,
  "agenceId": 1
}
```

## 3. Comparaison SQL de `findById` (étape 7)

- Avant (`iVehiculeRepository.findById(id)`) : 1 requête pour le véhicule, puis 1 requête pour l'agence et
  1 requête pour les équipements lorsque `toDto` lit ces associations LAZY → **3 requêtes**.
- Après (J7, `LEFT JOIN FETCH v.agence LEFT JOIN FETCH v.equipements`) : **1 seule requête** avec les jointures.

## 4. Réponses aux questions

**Question 1 — Pourquoi `VehiculeResponseDTO` contient l'id et le statut alors que `VehiculeRequestDTO` ne les contient pas ?**

L'id est généré par la base (`@GeneratedValue IDENTITY`) et le statut initial est fixé par le système
(`DISPONIBLE`, constante du mapper). Le client ne doit donc pas pouvoir les choisir à la création : les mettre dans
le DTO de requête permettrait d'écraser un véhicule existant ou de créer un véhicule directement « LOUE ». En
réponse, en revanche, le client a besoin de l'id pour référencer la ressource créée et du statut pour connaître
son état.

**Question 2 — Pourquoi `toDto` doit-il s'exécuter dans la méthode `@Transactional` du service et pas dans le contrôleur ?**

`agence` et `equipements` sont en `FetchType.LAZY` : ils ne sont chargés qu'au moment où on les lit. `toDto`
lit `vehicule.getAgence().getNomAgence()` et parcourt `vehicule.getEquipements()`, ce qui exige une session
Hibernate ouverte. Dans la transaction du service la session est active ; dans le contrôleur elle serait fermée
et provoquerait une `LazyInitializationException` (le projet a `spring.jpa.open-in-view=true`, qui masque le
problème mais garde une connexion ouverte pendant tout le traitement HTTP — mauvaise pratique). De plus, la
couche Service renvoie des DTO : aucune entité JPA ne sort vers la couche Web.

**Question 3 — Pourquoi placer les contraintes de validation sur le DTO de requête plutôt que sur l'entité `vehicule` ?**

Le DTO de requête représente exactement ce que le client envoie : on valide les données à l'entrée de l'API,
avant d'atteindre le service, avec des messages adaptés à ce cas d'usage (création). L'entité, elle, est
utilisée dans plusieurs contextes (création, mise à jour, affectation, chargement depuis la base) et contient
des attributs non saisis par le client (`idVehicule`, `statut`, `agence`) ; des contraintes dessus seraient
déclenchées dans des cas où elles n'ont pas de sens, et mélangeraient règles d'API et modèle de persistance.
Enfin `agenceId` n'existe que dans le DTO : sa présence ne peut être vérifiée qu'à ce niveau.
