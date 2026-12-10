# AutoLoc API


### Question 1 — Pourquoi `VehiculeResponseDTO` contient l'id et le statut, alors que `VehiculeRequestDTO` ne les contient pas ?

Le DTO de requête contient uniquement ce que le client de l'API a le droit de saisir. Le DTO de réponse contient ce qu'on lui renvoie.

- **L'id** est généré par la base (`GenerationType.IDENTITY`). Le client ne doit pas le choisir : si un id était envoyé, `save` ferait un `merge` et pourrait écraser un véhicule existant. En revanche, la réponse doit le contenir pour que le client puisse ensuite désigner la ressource (`GET`, `PUT`, `DELETE /api/vehicules/{id}`).
- **Le statut** est géré par les règles métier : un nouveau véhicule est toujours `DISPONIBLE` (constante dans `toEntity`). Il passe ensuite à `LOUE` ou `MAINTENANCE` par des opérations métier, pas par une saisie libre. Le client a besoin de le lire (est-ce que le véhicule est disponible ?), mais pas de le fixer.

### Question 2 — Pourquoi la conversion `toDto` doit-elle s'exécuter dans la méthode `@Transactional` du service et pas dans le contrôleur ?

`toDto` lit `vehicule.getEquipements()`. C'est une association `@ManyToMany`, chargée à la demande par défaut : Hibernate ne charge la collection qu'au moment où on la parcourt, et il lui faut pour cela une session (contexte de persistance) encore ouverte.

- Dans la méthode `@Transactional` du service, la session est ouverte : la collection est chargée normalement.
- Dans le contrôleur, la transaction est déjà terminée : on obtient une `LazyInitializationException`. Ça peut sembler marcher avec `spring.jpa.open-in-view=true`, mais cette option ne fait que cacher le problème : elle garde la connexion à la base pendant toute la requête HTTP et lance des requêtes SQL depuis la couche web (risque de N+1).

C'est aussi une question d'architecture en couches : le service renvoie des DTO, et le contrôleur ne manipule jamais les entités.

### Question 3 — Pourquoi place-t-on les contraintes de validation sur le DTO de requête plutôt que sur l'entité `Vehicule` ?

- **La validation se fait à l'entrée de l'API** : avec `@Valid @RequestBody`, les données sont contrôlées dès leur arrivée, avant d'atteindre le service. Le client reçoit un **400** avec un message par champ. Sur l'entité, la validation n'aurait lieu qu'à l'enregistrement par Hibernate (`ConstraintViolationException`, donc une erreur 500 et tardive).
- **Les règles dépendent du cas d'utilisation** : certains champs n'existent que dans le DTO (`agenceId`), et la création et la modification peuvent avoir des règles différentes. L'entité, elle, est partagée par tous les traitements.
- **Séparation des responsabilités** : l'entité décrit la persistance (base de données), le DTO décrit le format de l'API. Le format de l'API peut évoluer sans toucher au modèle JPA.
- Des champs remplis par le serveur (`id`, `statut`, `agence`) bloqueraient la validation s'ils étaient annotés `@NotNull` sur l'entité, alors que le client ne les envoie pas.
