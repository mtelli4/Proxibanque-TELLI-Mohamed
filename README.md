# ProxiBanque — TELLI Mohamed

**Objectif :** modéliser en UML puis implémenter en Java (Spring Boot) le SI de ProxiBanque selon une architecture hexagonale, en commençant par le virement de compte à compte.
**Fait :** diagramme de classes ([docs/UML.drawio.png](proxibanque_TELLI_Mohamed/docs/UML.drawio.png)), arborescence hexagonale (`domain`, `application`, `adapter`, `config`), modèle `Customer` / `Account` (compte courant) avec crédit, débit et règle du découvert de 1000 €, port d'entrée `TransferUseCase`.
**Périmètre actuel :** uniquement le compte courant et les classes `Customer` et `Account`.
**À venir :** port de sortie `AccountRepositoryPort`, service `TransferService`, adaptateurs (persistance puis web), configuration des beans, tests unitaires du domaine.
**Ensuite :** compte épargne, cartes bancaires, agences / conseillers, simulations de crédit et audit.
