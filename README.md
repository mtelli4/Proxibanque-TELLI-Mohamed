# ProxiBanque — TELLI Mohamed

**Objectif :** modéliser en UML puis implémenter en Java (Spring Boot) le SI de ProxiBanque selon une architecture hexagonale, en commençant par le virement de compte à compte.

**Périmètre actuel :** uniquement le compte courant et les classes `Customer` et `Account`.

**Fait :**
- diagramme de classes ([docs/UML.drawio.png](proxibanque_TELLI_Mohamed/docs/UML.drawio.png)) ;
- domaine : `Account` (crédit, débit, découvert de 1000 €) et `Customer` ;
- virement de bout en bout : ports `TransferUseCase` et `AccountRepositoryPort`, service `TransferService`, persistance en mémoire, API REST avec gestion des erreurs.

**À venir :** tests unitaires du domaine et du service, consultation d'un compte, montants en `BigDecimal`, persistance JPA.

**Ensuite :** gestion des clients, compte épargne, cartes bancaires, agences / conseillers, simulations de crédit et audit.

## Lancer et tester

Prérequis : Java 21.

```bash
cd proxibanque_TELLI_Mohamed
./mvnw spring-boot:run
```

Deux comptes sont créés au démarrage : le compte 1 (500 €) et le compte 2 (0 €). Les données sont perdues à chaque redémarrage.

```bash
curl -i -X POST localhost:8080/transfers -H "Content-Type: application/json" -d '{"srcId":1,"destId":2,"amount":100}'
```

| Réponse | Cas |
|---|---|
| 200 | virement effectué |
| 400 | montant ou identifiant invalide, compte introuvable, source et destination identiques |
| 422 | découvert autorisé dépassé |
